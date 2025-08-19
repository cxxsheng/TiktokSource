package X;

import com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo;
import com.ss.android.ugc.aweme.mob.PoiChainDurationMonitor;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0zWL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1903340zWL {
    public static final C1903340zWL LIZ = new C1903340zWL();
    public static final ThreadLocal<String> LIZIZ = new ThreadLocal<>();
    public static final Map<String, PoiChainDurationMonitor> LIZJ = new LinkedHashMap();
    public static final Map<String, C0H2R> LIZLLL = new LinkedHashMap();

    public static void LIZ(String str, PoiChainDurationMonitor poiChainDurationMonitor, C0H2R c0h2r, HashMap map, DitoPageInfo ditoPageInfo) {
        String str2;
        String str3;
        String str4;
        Map<String, String> map2;
        String str5;
        Map<String, String> map3;
        Map<String, String> map4;
        Map<String, String> map5;
        String id;
        String id2 = null;
        if (ditoPageInfo != null) {
            id2 = ditoPageInfo.getId();
        }
        String str6 = "";
        if (C041T.LIZ(id2)) {
            Map<String, String> map6 = poiChainDurationMonitor.LJ;
            if (ditoPageInfo == null || (id = ditoPageInfo.getId()) == null) {
                id = "";
            }
            ((ConcurrentHashMap) map6).put("dito_page_entity_id", id);
        }
        if (c0h2r == null || (map5 = c0h2r.LIZLLL) == null || !((HashMap) map5).containsKey("req_total") || (str2 = (String) ((HashMap) c0h2r.LIZLLL).get("req_total")) == null) {
            str2 = "";
        }
        if (c0h2r == null || (map4 = c0h2r.LIZLLL) == null || !((HashMap) map4).containsKey("response_content_length") || (str3 = (String) ((HashMap) c0h2r.LIZLLL).get("response_content_length")) == null) {
            str3 = "";
        }
        if (c0h2r == null || (map3 = c0h2r.LIZLLL) == null || !((HashMap) map3).containsKey("before_req") || (str4 = (String) ((HashMap) c0h2r.LIZLLL).get("before_req")) == null) {
            str4 = "";
        }
        if (c0h2r != null && (map2 = c0h2r.LIZLLL) != null && ((HashMap) map2).containsKey("after_req") && (str5 = (String) ((HashMap) c0h2r.LIZLLL).get("after_req")) != null) {
            str6 = str5;
        }
        C1906320zb9.LJIIJ(poiChainDurationMonitor, str2, str3, str4, str6, map, ditoPageInfo);
        LIZLLL.remove(str);
        LIZJ.remove(str);
    }
}
