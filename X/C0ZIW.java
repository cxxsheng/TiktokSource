package X;

import android.content.Context;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;

@ABKey("search_commodity_tab_can_scroll")
/* renamed from: X.0ZIW, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZIW {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Context context) {
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ == null || !ecommerceServiceLIZIZ.LJJIIZ(context) || ABManager.getInstance().getIntValue(true, "search_commodity_tab_can_scroll", 31744, 0) != 1) {
            return false;
        }
        return true;
    }
}
