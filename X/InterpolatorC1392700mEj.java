package X;

import android.view.animation.Interpolator;

/* renamed from: X.0mEj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class InterpolatorC1392700mEj implements Interpolator {
    public final float LIZ;

    public InterpolatorC1392700mEj() {
        this(2.3f);
    }

    public InterpolatorC1392700mEj(float f) {
        this.LIZ = f;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        if (f == 1.0f) {
            return 1.0f;
        }
        return (float) ((Math.pow(2.0d, (-10) * f) * Math.sin(((f - (r7 / 4)) * 6.283185307179586d) / this.LIZ)) + 1);
    }
}
