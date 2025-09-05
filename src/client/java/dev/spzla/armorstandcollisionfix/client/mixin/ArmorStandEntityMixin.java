package dev.spzla.armorstandcollisionfix.client.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin(ArmorStandEntity.class)
public class ArmorStandEntityMixin
{
    @Inject(method = "tickCramming", at = @At("HEAD"), cancellable = true)
    private void ascf$fixCramming(CallbackInfo ci)
    {
        if (((ArmorStandEntity)(Object)this).isInvisible() || ((ArmorStandEntity)(Object)this).isMarker())
            ci.cancel();
    }
}
