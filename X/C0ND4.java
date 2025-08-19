package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ecom_mall_homepage_report_last_action")
/* renamed from: X.0ND4, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0ND4 {
    public static final C0ND4 LIZ = new C0ND4();

    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "ecom_mall_homepage_report_last_action", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
