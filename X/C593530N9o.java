package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ecom_mall_need_check_login_state")
/* renamed from: X.0N9o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C593530N9o {
    public static final C593530N9o LIZ = new C593530N9o();

    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "ecom_mall_need_check_login_state", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
