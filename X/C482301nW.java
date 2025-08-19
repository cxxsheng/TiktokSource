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

@ABKey("hide_pendant_settings")
/* renamed from: X.01nW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C482301nW {
    public static final List<String> LIZ;

    static {
        List<String> list;
        String stringValue = ABManager.getInstance().getStringValue(true, "hide_pendant_settings", 31744, "[search_order_center, search_product_detail, search_hybrid_product_channel, ecom_billion_subsidy, order_list_page, search_order_center_ecom_brand_channel, search_order_center_supermarket_retail_mall, search_order_center_supermarket_pop_mall]");
        Type type = new TypeToken<List<? extends String>>() { // from class: X.01nX
        }.getType();
        try {
            SearchJson searchJson = SearchJson.LIZ;
            Intrinsics.checkNotNull(type);
            searchJson.getClass();
            list = (List) SearchJson.LIZJ(stringValue, type);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set1.hid1", "ghipenli", "java/lang/Exception", ProfileManager.VERSION);
            SearchJson searchJson2 = SearchJson.LIZ;
            Intrinsics.checkNotNull(type);
            searchJson2.getClass();
            list = (List) SearchJson.LIZJ("[search_order_center, search_product_detail, search_hybrid_product_channel, ecom_billion_subsidy, order_list_page, search_order_center_ecom_brand_channel, search_order_center_supermarket_retail_mall, search_order_center_supermarket_pop_mall]", type);
        }
        LIZ = list;
    }
}
