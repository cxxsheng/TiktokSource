package X;

import android.view.VelocityTracker;

/* renamed from: X.1EYT, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EYT {
    public static float LIZ(VelocityTracker velocityTracker, int i) {
        return velocityTracker.getAxisVelocity(i);
    }

    public static boolean LIZJ(VelocityTracker velocityTracker, int i) {
        return velocityTracker.isAxisSupported(i);
    }

    public static float LIZIZ(VelocityTracker velocityTracker, int i, int i2) {
        return velocityTracker.getAxisVelocity(i, i2);
    }
}
