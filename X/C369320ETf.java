package X;

import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0ETf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C369320ETf {
    public static final void LIZ(AbstractC369480ETv abstractC369480ETv, InterfaceC369350ETi paint, C0EV2 state, float f, float[] parentMatrix, AnimatedNumber animatedNumber, Function0 size, C23614096z gradientCache) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(parentMatrix, "parentMatrix");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(gradientCache, "gradientCache");
        paint.LJII(((C0FBA) C370240EWt.LIZ(null, state, new C0FBA(paint.LIZ()))).LIZ);
        paint.setAlpha(f);
        if (animatedNumber != null) {
            paint.setAlpha(RangesKt___RangesKt.coerceIn(paint.getAlpha() * C0EU7.LJI(animatedNumber, state), 0.0f, 1.0f));
        }
        paint.setAlpha(RangesKt___RangesKt.coerceIn(((Number) C370240EWt.LIZ(null, state, Float.valueOf(paint.getAlpha()))).floatValue(), 0.0f, 1.0f));
        paint.LJFF((C0FD9) C370240EWt.LIZ(null, state, paint.getColorFilter()));
        paint.LIZJ(((C0FDA) C370240EWt.LIZ(null, state, new C0FDA(paint.LJI()))).LIZ);
    }
}
