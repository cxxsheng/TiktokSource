package X;

import android.view.animation.Interpolator;

/* renamed from: X.0DlI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class InterpolatorC352610DlI implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        if (f != 0.0f && f != 1.0f) {
            double d = f;
            double d2 = 4.0f;
            return (float) ((Math.pow(2.0d, (-10) * d) * Math.sin(((d - (d2 / 4.0d)) * 6.283185307179586d) / d2)) + 1);
        }
        return f;
    }
}
