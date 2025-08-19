package X;

import android.content.Context;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;

@ABKey("ec_search_default_ambient_color")
/* renamed from: X.0ZIX, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZIX {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Context context) {
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ == null || !ecommerceServiceLIZIZ.LJJIIZ(context) || ABManager.getInstance().getIntValue(true, "ec_search_default_ambient_color", 31744, 0) != 1) {
            return false;
        }
        return true;
    }
}
