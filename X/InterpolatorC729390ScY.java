package X;

import android.view.animation.Interpolator;

/* renamed from: X.0ScY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class InterpolatorC729390ScY implements Interpolator {
    public final float LIZ;

    public InterpolatorC729390ScY(float f) {
        this.LIZ = f;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return (float) ((Math.pow(2.0d, (-10) * f) * Math.sin(((f - (r6 / 4)) * 6.283185307179586d) / this.LIZ)) + 1);
    }
}
