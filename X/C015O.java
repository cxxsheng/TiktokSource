package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_ecom_anchor_second_line_show_by_edge_Intelligence")
/* renamed from: X.015O, reason: invalid class name */
/* loaded from: classes.dex */
public final class C015O {
    public static boolean LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "enable_ecom_anchor_second_line_show_by_edge_Intelligence", 31744, false)) {
            return true;
        }
        return false;
    }
}
