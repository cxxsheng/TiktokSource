package X;

import com.ss.android.ugc.aweme.sticker.repository.api.util.StickerFileFunctions;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G75, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G75 implements C0RWK {
    public final Function0<C0GDR> LIZ;
    public final C0G77 LIZIZ;

    @Override // X.C0RWK
    public final boolean LIZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return LIZIZ(effect, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0G75(Function0<? extends C0GDR> effectPlatform, C0G77 configure) {
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(configure, "configure");
        this.LIZ = effectPlatform;
        this.LIZIZ = configure;
    }

    @Override // X.C0RWK
    public final boolean LIZJ(Effect effect, boolean z) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        C0GDR c0gdrInvoke = this.LIZ.invoke();
        C0G77 c0g77 = this.LIZIZ;
        return StickerFileFunctions.checkEffectDownloaded(c0gdrInvoke, effect, c0g77.LJIJI, z, c0g77.LJJIJIIJI);
    }

    @Override // X.C0RWK
    public final boolean LIZIZ(Effect effect, boolean z) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (Intrinsics.areEqual(this.LIZIZ.LJIILLIIL, effect.getEffect_id())) {
            return true;
        }
        return StickerFileFunctions.checkEffectExist(this.LIZ.invoke(), effect, this.LIZIZ.LJIJI, z);
    }
}
