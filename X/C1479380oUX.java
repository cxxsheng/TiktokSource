package X;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0oUX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1479380oUX {
    public static final C1479420oUb LIZIZ(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "<this>");
        return new C1479420oUb(rect.left, rect.top);
    }

    public static final C1479400oUZ LIZJ(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "<this>");
        return new C1479400oUZ(motionEvent.getRawX(), motionEvent.getRawY());
    }

    public static final C1479400oUZ LJIIL(C1479420oUb c1479420oUb) {
        Intrinsics.checkNotNullParameter(c1479420oUb, "<this>");
        return new C1479400oUZ(c1479420oUb.LIZIZ().intValue(), c1479420oUb.LIZJ().intValue());
    }

    public static final float LJI(C1479400oUZ c1479400oUZ) {
        Intrinsics.checkNotNullParameter(c1479400oUZ, "<this>");
        return (float) Math.sqrt((c1479400oUZ.LIZIZ().floatValue() * c1479400oUZ.LIZIZ().floatValue()) + (c1479400oUZ.LIZJ().floatValue() * c1479400oUZ.LIZJ().floatValue()));
    }

    public static final C1479420oUb LJIIIIZZ(C1479400oUZ c1479400oUZ) {
        Intrinsics.checkNotNullParameter(c1479400oUZ, "<this>");
        return new C1479420oUb(MathKt__MathJVMKt.roundToInt(c1479400oUZ.LIZIZ().floatValue()), MathKt__MathJVMKt.roundToInt(c1479400oUZ.LIZJ().floatValue()));
    }

    public static final float LIZ(C1479400oUZ a, C1479400oUZ b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        C1479400oUZ c1479400oUZLJ = LJ(b, a);
        float f = c1479400oUZLJ.LIZ;
        float f2 = c1479400oUZLJ.LIZIZ;
        return (float) Math.sqrt((f * f) + (f2 * f2));
    }

    public static final void LJIIIZ(Rect rect, C1479420oUb value) {
        Intrinsics.checkNotNullParameter(rect, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        rect.offsetTo(value.LIZIZ().intValue(), value.LIZJ().intValue());
    }

    public static final void LIZLLL(Rect rect, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(rect, "rect");
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(view.getTranslationX());
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(view.getTranslationY());
        rect.set(view.getLeft() + iRoundToInt, view.getTop() + iRoundToInt2, view.getRight() + iRoundToInt, view.getBottom() + iRoundToInt2);
    }

    public static final C1479400oUZ LJ(C1479400oUZ c1479400oUZ, C1479400oUZ rhs) {
        Intrinsics.checkNotNullParameter(c1479400oUZ, "<this>");
        Intrinsics.checkNotNullParameter(rhs, "rhs");
        return new C1479400oUZ(c1479400oUZ.LIZIZ().floatValue() - rhs.LIZIZ().floatValue(), c1479400oUZ.LIZJ().floatValue() - rhs.LIZJ().floatValue());
    }

    public static final C1479420oUb LJFF(C1479420oUb c1479420oUb, C1479420oUb rhs) {
        Intrinsics.checkNotNullParameter(c1479420oUb, "<this>");
        Intrinsics.checkNotNullParameter(rhs, "rhs");
        return new C1479420oUb(c1479420oUb.LIZIZ().intValue() - rhs.LIZIZ().intValue(), c1479420oUb.LIZJ().intValue() - rhs.LIZJ().intValue());
    }

    public static final C1479400oUZ LJII(C1479400oUZ c1479400oUZ, C1479400oUZ rhs) {
        Intrinsics.checkNotNullParameter(c1479400oUZ, "<this>");
        Intrinsics.checkNotNullParameter(rhs, "rhs");
        return new C1479400oUZ(c1479400oUZ.LIZIZ().floatValue() + rhs.LIZIZ().floatValue(), c1479400oUZ.LIZJ().floatValue() + rhs.LIZJ().floatValue());
    }

    public static final void LJIIJ(View view, C1479400oUZ value) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        view.setX(value.LIZIZ().floatValue());
        view.setY(value.LIZJ().floatValue());
    }

    public static final int LJIIJJI(C1479420oUb c1479420oUb, C1479420oUb rhs) {
        Intrinsics.checkNotNullParameter(c1479420oUb, "<this>");
        Intrinsics.checkNotNullParameter(rhs, "rhs");
        return (c1479420oUb.LIZIZ().intValue() * rhs.LIZIZ().intValue()) + (c1479420oUb.LIZJ().intValue() * rhs.LIZJ().intValue());
    }
}
