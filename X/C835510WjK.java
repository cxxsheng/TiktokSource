package X;

import android.animation.TypeEvaluator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0WjK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C835510WjK implements TypeEvaluator<String> {
    public final int LIZ;
    public final double LIZIZ;

    public C835510WjK(int i) {
        this.LIZ = i;
        this.LIZIZ = 1.0d;
        this.LIZIZ = i > 0 ? Math.pow(10.0d, i) : 1.0d;
    }

    @Override // android.animation.TypeEvaluator
    public final String evaluate(float f, String str, String str2) throws NumberFormatException {
        Object objValueOf;
        String startValue = str;
        String endValue = str2;
        Intrinsics.checkNotNullParameter(startValue, "startValue");
        Intrinsics.checkNotNullParameter(endValue, "endValue");
        float f2 = Float.parseFloat(startValue);
        float f3 = Float.parseFloat(endValue);
        if (this.LIZ > 0) {
            objValueOf = Double.valueOf(MathKt__MathJVMKt.roundToInt((f2 + (f * (f3 - f2))) * this.LIZIZ) / this.LIZIZ);
        } else {
            objValueOf = Integer.valueOf(MathKt__MathJVMKt.roundToInt(f2 + (f * (f3 - f2))));
        }
        return objValueOf.toString();
    }
}
