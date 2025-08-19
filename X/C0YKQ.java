package X;

import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YKQ, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YKQ {
    public static String LIZ(SearchAggregateCommodity commodity) {
        Intrinsics.checkNotNullParameter(commodity, "commodity");
        String commonCardInfo = commodity.getCommonCardInfo();
        if (commonCardInfo != null) {
            if (Intrinsics.areEqual(commonCardInfo, "live_inner_shop")) {
                return "shop_product_card";
            }
            if (Intrinsics.areEqual(commonCardInfo, "live_inner_window")) {
                return "window_product_card";
            }
            return "product_card";
        }
        return "product_card";
    }
}
