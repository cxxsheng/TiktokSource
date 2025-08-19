package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_new_hubble_search_history_list")
/* renamed from: X.015e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3183015e {
    public static boolean LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "enable_new_hubble_search_history_list", 31744, false)) {
            return true;
        }
        return false;
    }
}
