package X;

import android.graphics.PointF;
import com.bytedance.android.live.liveinteract.utils.EPointF;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0scg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1638190scg {
    public static float LIZ(PointF originPoint, PointF pointA, EPointF pointB) {
        Intrinsics.checkNotNullParameter(originPoint, "originPoint");
        Intrinsics.checkNotNullParameter(pointA, "pointA");
        Intrinsics.checkNotNullParameter(pointB, "pointB");
        PointF pointF = new PointF(pointA.x - originPoint.x, pointA.y - originPoint.y);
        PointF pointF2 = new PointF(((PointF) pointB).x - originPoint.x, ((PointF) pointB).y - originPoint.y);
        float f = (pointF.x * pointF2.y) - (pointF.y * pointF2.x);
        PointF pointF3 = new PointF(pointA.x - originPoint.x, pointA.y - originPoint.y);
        PointF pointF4 = new PointF(((PointF) pointB).x - originPoint.x, ((PointF) pointB).y - originPoint.y);
        PointF pointF5 = new PointF(pointA.x - originPoint.x, pointA.y - originPoint.y);
        PointF pointF6 = new PointF(((PointF) pointB).x - originPoint.x, ((PointF) pointB).y - originPoint.y);
        float f2 = (pointF5.x * pointF6.x) + (pointF5.y * pointF6.y);
        float f3 = pointF3.x;
        float f4 = pointF3.y;
        double dSqrt = Math.sqrt((f3 * f3) + (f4 * f4));
        float f5 = pointF4.x;
        float f6 = pointF4.y;
        double degrees = Math.toDegrees(Math.acos(f2 / (dSqrt * Math.sqrt((f5 * f5) + (f6 * f6)))));
        if (f > 0.0f) {
            return (float) degrees;
        }
        return 0 - ((float) degrees);
    }
}
