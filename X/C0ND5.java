package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ecom_mall_homepage_leave_timeout_fresh")
/* renamed from: X.0ND5, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0ND5 {
    public static final C0ND5 LIZ = new C0ND5();

    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "ecom_mall_homepage_leave_timeout_fresh", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
