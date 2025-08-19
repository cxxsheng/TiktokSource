package X;

import android.view.animation.Interpolator;

/* renamed from: X.0mEh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class InterpolatorC1392680mEh implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return (float) ((Math.pow(2.0d, (-10) * f) * Math.sin(((f - (4.0f / 4)) * 6.283185307179586d) / 4.0f)) + 1);
    }
}
