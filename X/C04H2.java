package X;

import android.graphics.PointF;

/* renamed from: X.04H2, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04H2 {
    public final PointF LIZ;
    public final PointF LIZIZ;
    public final PointF LIZJ;

    public C04H2(float f, float f2) {
        PointF pointF = new PointF();
        this.LIZ = pointF;
        PointF pointF2 = new PointF();
        this.LIZIZ = pointF2;
        PointF pointF3 = new PointF();
        this.LIZJ = pointF3;
        pointF.x = f;
        float f3 = C04H4.LIZ;
        pointF.y = (-f2) * f3;
        pointF2.x = f;
        pointF2.y = 0.0f;
        pointF3.x = f;
        pointF3.y = f2 * f3;
    }
}
