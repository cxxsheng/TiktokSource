package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ec_shop_anchor_burying_opt")
/* renamed from: X.015Q, reason: invalid class name */
/* loaded from: classes.dex */
public final class C015Q {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "ec_shop_anchor_burying_opt", 31744, 1) == 1) {
            return true;
        }
        return false;
    }
}
