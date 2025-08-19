package X;

import android.view.animation.Interpolator;

/* renamed from: X.1EB2, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EB2 implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return 1 - ((float) Math.pow(0.7f, f * 2));
    }
}
