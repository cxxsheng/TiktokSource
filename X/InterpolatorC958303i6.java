package X;

import android.view.animation.Interpolator;

/* renamed from: X.03i6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class InterpolatorC958303i6 implements Interpolator {
    public final float LIZ;

    public InterpolatorC958303i6(float f) {
        this.LIZ = f;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        if (f != 0.0f && f != 1.0f) {
            double dPow = Math.pow(2.0d, (-7) * f);
            float f2 = this.LIZ;
            return (float) ((dPow * Math.sin(((f - (f2 / 4.0d)) * 6.283185307179586d) / f2)) + 1);
        }
        return f;
    }
}
