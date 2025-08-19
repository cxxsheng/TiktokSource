package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ec_shop_anchor_red_packet_opt")
/* renamed from: X.0cjG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027230cjG {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "ec_shop_anchor_red_packet_opt", 31744, 0) == 0) {
            return true;
        }
        return false;
    }
}
