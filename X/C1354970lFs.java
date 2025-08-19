package X;

import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;

/* renamed from: X.0lFs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1354970lFs {
    public static boolean LIZ(int i) {
        Integer ecom_pdp_panel_clear_live_pendant_type = ECLiveABUtils.INSTANCE.getECOM_PDP_PANEL_CLEAR_LIVE_PENDANT_TYPE();
        if (ecom_pdp_panel_clear_live_pendant_type != null) {
            if (ecom_pdp_panel_clear_live_pendant_type.intValue() == 3 || ((ecom_pdp_panel_clear_live_pendant_type.intValue() == 2 && i >= 1) || (ecom_pdp_panel_clear_live_pendant_type.intValue() == 1 && i < 1))) {
                return true;
            }
            return false;
        }
        return false;
    }
}
