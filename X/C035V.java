package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("mate_hot_active_enable")
/* renamed from: X.035V, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C035V {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "mate_hot_active_enable", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
