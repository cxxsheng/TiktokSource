package X;

import io.github.alexzhirkevich.compottie.internal.animation.AnimatedVector2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EUE, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EUE {
    public static final List<Float> LIZ;
    public static final List<Float> LIZIZ;

    static {
        Float fValueOf = Float.valueOf(0.0f);
        LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{fValueOf, fValueOf, fValueOf});
        Float fValueOf2 = Float.valueOf(100.0f);
        LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{fValueOf2, fValueOf2, fValueOf2});
    }

    public static final AnimatedVector2.Default LIZIZ(AnimatedVector2.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return new AnimatedVector2.Default(LIZ, null, null);
    }

    public static final AnimatedVector2.Default LIZJ(AnimatedVector2.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return new AnimatedVector2.Default(LIZ, null, null);
    }

    public static final AnimatedVector2.Default LIZLLL(AnimatedVector2.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return new AnimatedVector2.Default(LIZIZ, null, null);
    }

    public static final void LJ(AnimatedVector2 animatedVector2) {
        Intrinsics.checkNotNullParameter(animatedVector2, "<this>");
        animatedVector2.getClass();
    }

    public static final void LJFF(AnimatedVector2 animatedVector2) {
        Intrinsics.checkNotNullParameter(animatedVector2, "<this>");
        animatedVector2.getClass();
    }

    public static final float LJI(List<Float> list) {
        return (float) Math.hypot(list.get(0).floatValue(), list.get(1).floatValue());
    }

    public static final void LIZ(C0F8Q c0f8q, List<Float> list, List<Float> list2, List<Float> list3, List<Float> list4) {
        c0f8q.LIZIZ(list.get(0).floatValue(), list.get(1).floatValue());
        if (LJI(list3) == 0.0f && LJI(list4) == 0.0f) {
            c0f8q.LJIILJJIL(list2.get(0).floatValue(), list2.get(1).floatValue());
        } else {
            c0f8q.LJIIL(list.get(0).floatValue() + list3.get(0).floatValue(), list.get(1).floatValue() + list3.get(1).floatValue(), list2.get(0).floatValue() + list4.get(0).floatValue(), list2.get(1).floatValue() + list4.get(1).floatValue(), list2.get(0).floatValue(), list2.get(1).floatValue());
        }
    }
}
