package de.pbil.client;

import java.util.List;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.Items;

/** Mace-Trainingsanzeige: zeigt Mace-Haltung, vertikale Bewegung und den Vanilla-Angriffscooldown.
 * Fuehrt selbst keine Angriffe aus und veraendert keine Spielerbewegung.
 */
final class MaceCheatsTraining {
    static void register(List<Module> list) {
        list.add(new TrainingModule());
    }

    private static final class TrainingModule extends Module {
        private double verticalSpeed;
        private float cooldown;
        private boolean holdingMace;

        TrainingModule() {
            super("Mace Cheats", Category.COMBAT, "Mace-Training: Vertikaltempo und Angriffscooldown");
            bool("Vertikaltempo anzeigen", true);
            bool("Cooldown anzeigen", true);
        }

        @Override
        public void onTick() {
            if (mc.player == null) return;
            verticalSpeed = mc.player.getDeltaMovement().y;
            holdingMace = mc.player.getMainHandItem().is(Items.MACE);
            cooldown = mc.player.getAttackStrengthScale(0.0F);
        }

        @Override
        public void onRender(GuiGraphics g, float partial) {
            if (mc.player == null) return;
            Hud.line(g, "Mace Cheats | TRAINING", Category.COMBAT.color);
            Hud.line(g, holdingMace ? "Mace: in der Hand" : "Mace: nicht ausgeruestet", holdingMace ? 0xFF65E58A : 0xFFFFC45C);
            if (settings.get(0).on()) {
                String phase = verticalSpeed > 0.08 ? "AUFWAERTS" : verticalSpeed < -0.08 ? "ABWAERTS" : "STABIL";
                Hud.line(g, String.format(java.util.Locale.ROOT, "Vertikal: %.2f m/s | %s", verticalSpeed, phase), Category.COMBAT.color);
            }
            if (settings.get(1).on()) {
                int pct = Math.max(0, Math.min(100, Math.round(cooldown * 100)));
                Hud.line(g, "Angriffscooldown: " + pct + "%", pct >= 100 ? 0xFF65E58A : 0xFFFFC45C);
            }
            Hud.line(g, "Tipp: Wind-Burst und Falltiming ueben", 0xFFB8C0CC);
        }
    }

    private MaceCheatsTraining() {}
}
