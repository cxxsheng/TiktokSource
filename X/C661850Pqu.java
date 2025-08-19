package X;

import android.animation.TypeEvaluator;
import android.graphics.PointF;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pqu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C661850Pqu implements TypeEvaluator<PointF> {
    public final PointF LIZ;

    public C661850Pqu(PointF controlPoint) {
        Intrinsics.checkNotNullParameter(controlPoint, "controlPoint");
        this.LIZ = controlPoint;
    }

    @Override // android.animation.TypeEvaluator
    public final PointF evaluate(float f, PointF pointF, PointF pointF2) {
        PointF startValue = pointF;
        PointF endValue = pointF2;
        Intrinsics.checkNotNullParameter(startValue, "startValue");
        Intrinsics.checkNotNullParameter(endValue, "endValue");
        PointF pointF3 = this.LIZ;
        PointF pointF4 = new PointF();
        float f2 = 1 - f;
        float f3 = f2 * f2;
        float f4 = 2 * f * f2;
        float f5 = f * f;
        pointF4.x = (startValue.x * f3) + (pointF3.x * f4) + (endValue.x * f5);
        pointF4.y = (f3 * startValue.y) + (f4 * pointF3.y) + (f5 * endValue.y);
        return pointF4;
    }
}
