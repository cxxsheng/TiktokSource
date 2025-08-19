package X;

import android.view.animation.Interpolator;

/* renamed from: X.0hxo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class InterpolatorC1228450hxo implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return 1 - ((float) Math.pow(0.8f, f * 2));
    }
}
