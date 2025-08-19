package X;

import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.window.shop.innerflow.ECWindowInnerFlowViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Nnv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609040Nnv {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZIZ(ECWindowInnerFlowViewModel eCWindowInnerFlowViewModel) {
        String strOptString;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        linkedHashMap.put("store_type", "window");
        linkedHashMap.put("author_id", eCWindowInnerFlowViewModel.Yk1("author_id", ""));
        linkedHashMap.put("anchor_id", eCWindowInnerFlowViewModel.Yk1("author_id", ""));
        JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(eCWindowInnerFlowViewModel.Yk1("pass_through_api", ""));
        if (jSONObjectOrNull == null || (strOptString = jSONObjectOrNull.optString("ecom_scene_id")) == null) {
            strOptString = "";
        }
        linkedHashMap.put("ecom_scene_id", strOptString);
        linkedHashMap.put("flow_type", String.valueOf(eCWindowInnerFlowViewModel.a.LIZJ));
        linkedHashMap.put("entrance_info", eCWindowInnerFlowViewModel.Yk1("entrance_info", ""));
        return linkedHashMap;
    }

    public static Map LIZ(ECWindowInnerFlowViewModel viewModel) {
        String strOptString;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = "";
        linkedHashMap.put("product_source_page", viewModel.Yk1("product_source_page", ""));
        linkedHashMap.put("store_source_page", viewModel.Yk1("store_source_page", ""));
        linkedHashMap.put("store_source_method", viewModel.Yk1("store_source_method", ""));
        linkedHashMap.put("store_group_type", viewModel.Yk1("store_group_type", ""));
        linkedHashMap.put("carrier_source", viewModel.Yk1("carrier_source", "store_page"));
        linkedHashMap.put("store_type", "window");
        linkedHashMap.put("product_form", "flow");
        linkedHashMap.put("request_id", viewModel.Yk1("request_id", ""));
        linkedHashMap.put("recommend_info", viewModel.Yk1("recommend_info", ""));
        int i = viewModel.a.LIZJ;
        if (i != 5) {
            if (i == 6) {
                linkedHashMap.put("source_method", "live_top");
                linkedHashMap.put("tab_name_second", "live_top_102");
            }
        } else {
            linkedHashMap.put("source_method", "live_top");
            linkedHashMap.put("tab_name_second", "live_top_101");
        }
        linkedHashMap.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        linkedHashMap.put("store_type", "window");
        linkedHashMap.put("author_id", viewModel.Yk1("author_id", ""));
        linkedHashMap.put("anchor_id", viewModel.Yk1("author_id", ""));
        JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(viewModel.Yk1("pass_through_api", ""));
        if (jSONObjectOrNull != null && (strOptString = jSONObjectOrNull.optString("ecom_scene_id")) != null) {
            str = strOptString;
        }
        linkedHashMap.put("ecom_scene_id", str);
        linkedHashMap.put("flow_type", String.valueOf(viewModel.a.LIZJ));
        return linkedHashMap;
    }

    public static Map LIZJ(int i, ECWindowInnerFlowViewModel innerFlowViewModel, String productId) {
        Intrinsics.checkNotNullParameter(innerFlowViewModel, "innerFlowViewModel");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Map mapLIZIZ = LIZIZ(innerFlowViewModel);
        mapLIZIZ.put("product_form", "flow");
        mapLIZIZ.put("product_id", productId);
        mapLIZIZ.put("product_orders", String.valueOf(i));
        mapLIZIZ.put("bst_group_type", "product");
        return mapLIZIZ;
    }

    public static void LIZLLL(ECWindowInnerFlowViewModel innerFlowViewModel, String area, Pair... pairs) {
        Intrinsics.checkNotNullParameter(innerFlowViewModel, "innerFlowViewModel");
        Intrinsics.checkNotNullParameter(area, "area");
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        Map<String, String> mapLIZIZ = LIZIZ(innerFlowViewModel);
        mapLIZIZ.put("click_area", area);
        MapsKt__MapsKt.putAll(mapLIZIZ, pairs);
        innerFlowViewModel.doEventAction("click_product_flow_other", mapLIZIZ, new Pair[0]);
    }
}
