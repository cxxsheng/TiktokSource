package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_ecom_anniex_card")
/* renamed from: X.01Az, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C333401Az {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "enable_ecom_anniex_card", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
