package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ec_shop_anchor_ecom_sec_ab")
/* renamed from: X.01B3, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01B3 {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "ec_shop_anchor_ecom_sec_ab", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
