package com.bytedance.android.livesdk.anim.interpolator;

import android.view.animation.BaseInterpolator;

/* loaded from: classes34.dex */
public class SpringInterpolator extends BaseInterpolator {
    public final float LIZ;

    public SpringInterpolator() {
        this.LIZ = 0.5f;
    }

    public SpringInterpolator(float f) {
        this.LIZ = f;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        if (f != 0.0f && f != 1.0f) {
            double dPow = Math.pow(2.0d, (-10.0f) * f);
            float f2 = this.LIZ;
            return (float) ((dPow * Math.sin(((f - (f2 / 4.0d)) * 6.283185307179586d) / f2)) + 1.0d);
        }
        return f;
    }
}
