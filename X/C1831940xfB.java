package X;

import android.view.animation.DecelerateInterpolator;

/* renamed from: X.0xfB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1831940xfB extends DecelerateInterpolator {
    public boolean LIZ;

    @Override // android.view.animation.DecelerateInterpolator, android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        if (this.LIZ) {
            float f2 = 1;
            return f2 - super.getInterpolation(f + f2);
        }
        return super.getInterpolation(f);
    }
}
