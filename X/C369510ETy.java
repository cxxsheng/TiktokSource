package X;

import io.github.alexzhirkevich.compottie.internal.effects.LayerEffect;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ETy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C369510ETy {
    public final C0EUN LIZ;

    public C369510ETy(C0EUN layer) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        this.LIZ = layer;
    }

    public final void LIZ(InterfaceC369350ETi paint, C0EV2 animationState, C0ET1 effectState) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(animationState, "animationState");
        Intrinsics.checkNotNullParameter(effectState, "effectState");
        List<LayerEffect> effects = this.LIZ.getEffects();
        int size = effects.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                effects.get(size).LIZ(paint, animationState, effectState);
                if (i < 0) {
                    break;
                } else {
                    size = i;
                }
            }
        }
        effectState.LIZIZ = paint;
    }
}
