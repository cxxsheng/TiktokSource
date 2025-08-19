package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("visual_search_ecom_tab_style")
/* renamed from: X.0h6J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1195280h6J {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        int intValue = ABManager.getInstance().getIntValue(true, "visual_search_ecom_tab_style", 31744, 0);
        if (intValue == 1 || intValue == 2) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        if (ABManager.getInstance().getIntValue(true, "visual_search_ecom_tab_style", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
