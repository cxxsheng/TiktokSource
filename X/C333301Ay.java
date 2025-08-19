package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ecom_search_gs_ban_pre_load")
/* renamed from: X.01Ay, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C333301Ay {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "ecom_search_gs_ban_pre_load", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
