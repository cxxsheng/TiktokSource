package X;

import android.graphics.PointF;
import android.view.animation.Interpolator;

/* renamed from: X.0BiM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class InterpolatorC299830BiM implements Interpolator {
    public final PointF LIZ;
    public final PointF LIZIZ;
    public final PointF LIZJ;
    public final PointF LIZLLL;
    public final PointF LJ;

    public InterpolatorC299830BiM(int i) {
        this(C299840BiN.LIZ(i)[0], C299840BiN.LIZ(i)[1], C299840BiN.LIZ(i)[2], C299840BiN.LIZ(i)[3]);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        float f2 = f;
        for (int i = 1; i < 14; i++) {
            PointF pointF = this.LJ;
            float f3 = 3;
            PointF pointF2 = this.LIZ;
            float f4 = pointF2.x * f3;
            pointF.x = f4;
            PointF pointF3 = this.LIZLLL;
            float f5 = ((this.LIZIZ.x - pointF2.x) * f3) - f4;
            pointF3.x = f5;
            PointF pointF4 = this.LIZJ;
            float f6 = (1 - pointF.x) - f5;
            pointF4.x = f6;
            float f7 = ((pointF.x + ((pointF3.x + (f6 * f2)) * f2)) * f2) - f;
            if (Math.abs(f7) < 0.001d) {
                break;
            }
            f2 -= f7 / (this.LJ.x + (((2 * this.LIZLLL.x) + ((f3 * this.LIZJ.x) * f2)) * f2));
        }
        PointF pointF5 = this.LJ;
        float f8 = 3;
        PointF pointF6 = this.LIZ;
        float f9 = pointF6.y * f8;
        pointF5.y = f9;
        PointF pointF7 = this.LIZLLL;
        float f10 = (f8 * (this.LIZIZ.y - pointF6.y)) - f9;
        pointF7.y = f10;
        PointF pointF8 = this.LIZJ;
        float f11 = (1 - pointF5.y) - f10;
        pointF8.y = f11;
        return f2 * (pointF5.y + ((pointF7.y + (f11 * f2)) * f2));
    }

    public InterpolatorC299830BiM(float f, float f2, float f3, float f4) {
        PointF pointF = new PointF(f, f2);
        PointF pointF2 = new PointF(f3, f4);
        this.LIZJ = new PointF();
        this.LIZLLL = new PointF();
        this.LJ = new PointF();
        float f5 = pointF.x;
        if (f5 >= 0.0f && f5 <= 1.0f) {
            float f6 = pointF2.x;
            if (f6 >= 0.0f && f6 <= 1.0f) {
                this.LIZ = pointF;
                this.LIZIZ = pointF2;
                return;
            } else {
                "pointEndX value must be in the range [0, 1]".toString();
                throw new IllegalArgumentException("pointEndX value must be in the range [0, 1]");
            }
        }
        "pointStart X value must be in the range [0, 1]".toString();
        throw new IllegalArgumentException("pointStart X value must be in the range [0, 1]");
    }
}
