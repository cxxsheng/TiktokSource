package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;

/* renamed from: X.0eC2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1083510eC2 {
    public static boolean LIZ;

    public static boolean LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "long_press_open_share_panel", 31744, false) && !ComplianceServiceProvider.businessService().isGuestMode()) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        if (ABManager.getInstance().getIntValue(true, "share_panel_im_strategy", 31744, 0) == 2) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        if (ABManager.getInstance().getIntValue(true, "share_panel_im_strategy", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
