package X;

import android.animation.TypeEvaluator;
import android.graphics.PointF;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WjL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C835520WjL implements TypeEvaluator<PointF> {
    @Override // android.animation.TypeEvaluator
    public final PointF evaluate(float f, PointF pointF, PointF pointF2) {
        PointF startValue = pointF;
        PointF endValue = pointF2;
        Intrinsics.checkNotNullParameter(startValue, "startValue");
        Intrinsics.checkNotNullParameter(endValue, "endValue");
        float f2 = endValue.y - startValue.y;
        if (f < 0.5f) {
            float f3 = 2;
            float f4 = f3 * f;
            float f5 = startValue.x;
            float f6 = 1 - f4;
            return new PointF((f6 * f6 * f5) + (f3 * f4 * f6 * (f5 - 8)) + (f4 * f4 * f5), startValue.y + (f2 * f));
        }
        float f7 = (float) ((f - 0.5d) * 2);
        float f8 = startValue.x;
        float f9 = 1 - f7;
        return new PointF((f9 * f9 * f8) + (2 * f7 * f9 * (8 + f8)) + (f7 * f7 * f8), startValue.y + (f2 * f));
    }
}
