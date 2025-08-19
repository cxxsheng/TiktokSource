package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ec_community_share_share_panel_duration_opt_v2")
/* renamed from: X.15kr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20652215kr {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "ec_community_share_share_panel_duration_opt_v2", 31744, 0) == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        if (ABManager.getInstance().getIntValue(true, "ec_community_share_share_panel_duration_opt_v2", 31744, 0) == 2) {
            return true;
        }
        return false;
    }
}
