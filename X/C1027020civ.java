package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ec_shop_anchor_fix_multi_report")
/* renamed from: X.0civ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027020civ {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "ec_shop_anchor_fix_multi_report", 31744, 1) == 1) {
            return true;
        }
        return false;
    }
}
