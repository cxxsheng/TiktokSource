package X;

import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;

/* renamed from: X.1Dux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class InterpolatorC2275321Dux implements Interpolator {
    public final Interpolator LIZ;

    public InterpolatorC2275321Dux() {
        this(new LinearInterpolator());
    }

    public InterpolatorC2275321Dux(Interpolator interpolator) {
        this.LIZ = interpolator;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return 1.0f - this.LIZ.getInterpolation(f);
    }
}
