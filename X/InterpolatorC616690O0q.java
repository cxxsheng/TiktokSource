package X;

import android.view.animation.Interpolator;

/* renamed from: X.0O0q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class InterpolatorC616690O0q implements Interpolator {
    public final float LIZ;

    public InterpolatorC616690O0q(float f) {
        this.LIZ = f;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        if (f != 0.0f && f != 1.0f) {
            double d = f;
            double dPow = Math.pow(2.0d, (-10) * d);
            float f2 = this.LIZ;
            return (float) ((dPow * Math.sin(((d - (f2 / 4.0d)) * 6.283185307179586d) / f2)) + 1);
        }
        return f;
    }
}
