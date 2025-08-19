package X;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import androidx.core.view.MotionEventCompat;

/* renamed from: X.0Wld, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class InterpolatorC836940Wld implements Interpolator {
    public final PointF LIZ;
    public final PointF LIZIZ;
    public final PointF LIZJ;
    public final PointF LIZLLL;
    public final PointF LJ;

    public InterpolatorC836940Wld(int i) {
        this(LIZ(i)[0], LIZ(i)[1], LIZ(i)[2], LIZ(i)[3]);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        float f2 = f;
        for (int i = 1; i < 14; i++) {
            PointF pointF = this.LJ;
            PointF pointF2 = this.LIZ;
            float f3 = pointF2.x * 3.0f;
            pointF.x = f3;
            PointF pointF3 = this.LIZLLL;
            float f4 = ((this.LIZIZ.x - pointF2.x) * 3.0f) - f3;
            pointF3.x = f4;
            PointF pointF4 = this.LIZJ;
            float f5 = (1.0f - pointF.x) - f4;
            pointF4.x = f5;
            float f6 = ((pointF.x + ((pointF3.x + (f5 * f2)) * f2)) * f2) - f;
            if (Math.abs(f6) < 0.001d) {
                break;
            }
            f2 -= f6 / (this.LJ.x + (((this.LIZLLL.x * 2.0f) + ((this.LIZJ.x * 3.0f) * f2)) * f2));
        }
        PointF pointF5 = this.LJ;
        PointF pointF6 = this.LIZ;
        float f7 = pointF6.y * 3.0f;
        pointF5.y = f7;
        PointF pointF7 = this.LIZLLL;
        float f8 = ((this.LIZIZ.y - pointF6.y) * 3.0f) - f7;
        pointF7.y = f8;
        PointF pointF8 = this.LIZJ;
        float f9 = (1.0f - pointF5.y) - f8;
        pointF8.y = f9;
        return f2 * (pointF5.y + ((pointF7.y + (f9 * f2)) * f2));
    }

    public static float[] LIZ(int i) {
        switch (i) {
            case 0:
                return new float[]{0.0f, 0.0f, 1.0f, 1.0f};
            case 1:
                return new float[]{0.47f, 0.0f, 0.745f, 0.715f};
            case 2:
                return new float[]{0.39f, 0.575f, 0.565f, 1.0f};
            case 3:
                return new float[]{0.445f, 0.05f, 0.55f, 0.95f};
            case 4:
                return new float[]{0.26f, 0.0f, 0.6f, 0.2f};
            case 5:
                return new float[]{0.4f, 0.8f, 0.74f, 1.0f};
            case 6:
                return new float[]{0.48f, 0.04f, 0.52f, 0.96f};
            case 7:
                return new float[]{0.4f, 0.0f, 0.68f, 0.06f};
            case 8:
                return new float[]{0.32f, 0.94f, 0.6f, 1.0f};
            case 9:
                return new float[]{0.66f, 0.0f, 0.34f, 1.0f};
            case 10:
                return new float[]{0.52f, 0.0f, 0.74f, 0.0f};
            case 11:
                return new float[]{0.26f, 1.0f, 0.48f, 1.0f};
            case 12:
                return new float[]{0.76f, 0.0f, 0.24f, 1.0f};
            case 13:
                return new float[]{0.64f, 0.0f, 0.78f, 0.0f};
            case 14:
                return new float[]{0.22f, 1.0f, 0.36f, 1.0f};
            case 15:
                return new float[]{0.84f, 0.0f, 0.16f, 1.0f};
            case 16:
                return new float[]{0.66f, 0.0f, 0.86f, 0.0f};
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return new float[]{0.14f, 1.0f, 0.34f, 1.0f};
            case 18:
                return new float[]{0.9f, 0.0f, 0.1f, 1.0f};
            case 19:
            default:
                return new float[]{0.15f, 0.12f, 0.0f, 1.0f};
            case 20:
                return new float[]{0.25f, 0.01f, 0.25f, 1.0f};
            case 21:
                return new float[]{0.33f, 0.0f, 0.67f, 1.0f};
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return new float[]{0.0f, 0.0f, 0.58f, 1.0f};
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return new float[]{0.42f, 0.0f, 0.58f, 1.0f};
        }
    }

    public InterpolatorC836940Wld(float f, float f2, float f3, float f4) {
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
            }
            throw new IllegalArgumentException("endX value must be in the range [0, 1]");
        }
        throw new IllegalArgumentException("startX value must be in the range [0, 1]");
    }
}
