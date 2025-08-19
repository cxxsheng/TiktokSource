package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ecom_order_homepage_mall_refresh_add_type_param")
/* renamed from: X.00iw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C199100iw {
    public static Integer LIZ;

    public static boolean LIZ() {
        if (LIZ == null) {
            LIZ = Integer.valueOf(ABManager.getInstance().getIntValue(true, "ecom_order_homepage_mall_refresh_add_type_param", 31744, 0));
        }
        Integer num = LIZ;
        if (num == null || num.intValue() != 1) {
            return false;
        }
        return true;
    }
}
