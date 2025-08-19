package X;

import android.view.animation.Interpolator;

/* renamed from: X.0y2P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class InterpolatorC1846340y2P implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return (float) ((Math.pow(2.0d, (-10) * f) * Math.sin(((f - (1.5f / 4)) * 6.283185307179586d) / 1.5f)) + 1);
    }
}
