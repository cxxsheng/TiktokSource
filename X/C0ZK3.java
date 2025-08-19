package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import org.json.JSONObject;

/* renamed from: X.0ZK3, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZK3 {
    public static void LIZ() {
        int i = (int) (C1193200h2x.LIZJ - C1193200h2x.LIZIZ);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", C1193200h2x.LJIIIIZZ);
        jSONObject.put("has_preload_lynx_view", C1193200h2x.LIZ);
        jSONObject.put("prerender_time", i);
        jSONObject.put("prerender_from_preload_number", C1193200h2x.LIZLLL);
        jSONObject.put("prerender_not_from_preload_number", C1193200h2x.LJ);
        jSONObject.put("open_prerender", C1193200h2x.LJFF);
        jSONObject.put("open_re_search_prerender", C1193200h2x.LJI);
        jSONObject.put("is_first_search", C1193200h2x.LJIIIZ);
        jSONObject.put("is_first_re_search", C1193200h2x.LJIIJ);
        jSONObject.put("preload_number", C1193200h2x.LJII);
        jSONObject.put("is_saas", 0);
        jSONObject.put("is_open_optimization_in_saas", 0);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_commodity_lynx_preload_duration", jSONObject, "com.ss.android.ugc.aweme.discover.metrics.SearchCommodityLynxPreloadDurationHelper", "com.ss.android.ugc.aweme.discover.metrics.SearchCommodityLynxPreloadDurationHelper", "sendSearchCommodityLynxPreloadLog", "()V", "0");
    }
}
