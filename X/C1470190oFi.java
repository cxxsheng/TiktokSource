package X;

import com.bytedance.android.livesdk.utils.DeviceScoreHelper;

/* renamed from: X.0oFi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1470190oFi {
    public static int LIZ() {
        return C1470200oFj.LIZ.getValue().LJ();
    }

    public static boolean LIZIZ() {
        float score = DeviceScoreHelper.getScore(false);
        if (LIZ() == 0 || score <= C1470200oFj.LIZ.getValue().LIZLLL()) {
            return false;
        }
        return true;
    }
}
