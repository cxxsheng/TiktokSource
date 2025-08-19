package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ec_shop_anchor_api_opt")
/* renamed from: X.01B4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01B4 {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "ec_shop_anchor_api_opt", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
