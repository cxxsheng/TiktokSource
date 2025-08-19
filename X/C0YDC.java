package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ecom_search_use_mini_pack")
/* renamed from: X.0YDC, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YDC {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "ecom_search_use_mini_pack", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
