package X;

import android.animation.TypeEvaluator;
import android.graphics.PointF;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pms, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C659350Pms implements TypeEvaluator<PointF> {
    public final PointF LIZ;
    public final PointF LIZIZ;

    public C659350Pms(PointF controlP1, PointF controlP2) {
        Intrinsics.checkNotNullParameter(controlP1, "controlP1");
        Intrinsics.checkNotNullParameter(controlP2, "controlP2");
        this.LIZ = controlP1;
        this.LIZIZ = controlP2;
    }

    @Override // android.animation.TypeEvaluator
    public final PointF evaluate(float f, PointF pointF, PointF pointF2) {
        PointF startValue = pointF;
        PointF endValue = pointF2;
        Intrinsics.checkNotNullParameter(startValue, "startValue");
        Intrinsics.checkNotNullParameter(endValue, "endValue");
        PointF p1 = this.LIZ;
        PointF p2 = this.LIZIZ;
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        PointF pointF3 = new PointF();
        float f2 = 1 - f;
        float f3 = 3;
        pointF3.x = (startValue.x * f2 * f2 * f2) + (p1.x * f3 * f * f2 * f2) + (p2.x * f3 * f * f * f2) + (endValue.x * f * f * f);
        pointF3.y = (startValue.y * f2 * f2 * f2) + (p1.y * f3 * f * f2 * f2) + (f3 * p2.y * f * f * f2) + (endValue.y * f * f * f);
        return pointF3;
    }
}
