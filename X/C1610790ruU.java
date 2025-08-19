package X;

import android.animation.TimeInterpolator;

/* renamed from: X.0ruU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1610790ruU implements TimeInterpolator {
    public static final C1610790ruU LIZ = new C1610790ruU();

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        double d = f;
        return (float) ((Math.pow(2.0d, (-10.0d) * d) * Math.sin(((d - (1.5d / 4)) * 6.283185307179586d) / 1.5d)) + 1);
    }
}
