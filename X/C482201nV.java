package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@ABKey("coin_task_settings")
/* renamed from: X.01nV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C482201nV {
    public static final List<String> LIZ;

    static {
        List<String> list;
        String stringValue = ABManager.getInstance().getStringValue(true, "coin_task_settings", 31744, "[search_order_center, search_product_detail, search_hybrid_product_channel, ecom_billion_subsidy, search_order_center_ecom_brand_channel, search_order_center_supermarket_retail_mall, search_order_center_supermarket_pop_mall,ecom_mix_manjian_page,large_value_coupon,ecom_mix_coupon_page,]");
        Type type = new TypeToken<List<? extends String>>() { // from class: X.01nU
        }.getType();
        try {
            SearchJson searchJson = SearchJson.LIZ;
            Intrinsics.checkNotNull(type);
            searchJson.getClass();
            list = (List) SearchJson.LIZJ(stringValue, type);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.gol3.coi27", "gfor8li", "java/lang/Exception", ProfileManager.VERSION);
            SearchJson searchJson2 = SearchJson.LIZ;
            Intrinsics.checkNotNull(type);
            searchJson2.getClass();
            list = (List) SearchJson.LIZJ("[search_order_center, search_product_detail, search_hybrid_product_channel, ecom_billion_subsidy, search_order_center_ecom_brand_channel, search_order_center_supermarket_retail_mall, search_order_center_supermarket_pop_mall,ecom_mix_manjian_page,large_value_coupon,ecom_mix_coupon_page,]", type);
        }
        LIZ = list;
    }
}
