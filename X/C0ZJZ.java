package X;

import com.bytedance.ies.abmock.ABManager;

/* renamed from: X.0ZJZ, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZJZ {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "realtime_rank_type", 31744, 0) > 0) {
            return true;
        }
        return false;
    }
}
