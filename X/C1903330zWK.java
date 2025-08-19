package X;

import com.bytedance.locallife.biz.fmp.PoiChainDurationMonitor;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0zWK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1903330zWK {
    public static final C1903330zWK LIZ = new C1903330zWK();
    public static final ThreadLocal<String> LIZIZ = new ThreadLocal<>();
    public static final Map<String, PoiChainDurationMonitor> LIZJ = new LinkedHashMap();
    public static final Map<String, C1014760cP9> LIZLLL = new LinkedHashMap();

    public static void LIZ(String str, PoiChainDurationMonitor poiChainDurationMonitor, C1014760cP9 c1014760cP9, HashMap map, DitoPageInfo ditoPageInfo) {
        String str2;
        String str3;
        String str4;
        Map<String, String> map2;
        String str5;
        Map<String, String> map3;
        Map<String, String> map4;
        Map<String, String> map5;
        String pageId;
        String id = null;
        if (ditoPageInfo != null) {
            id = ditoPageInfo.getId();
        }
        String str6 = "";
        if (C028N.LIZ(id)) {
            Map<String, String> map6 = poiChainDurationMonitor.LJ;
            if (ditoPageInfo == null || (pageId = ditoPageInfo.getPageId()) == null) {
                pageId = "";
            }
            ((ConcurrentHashMap) map6).put("dito_page_entity_id", pageId);
        }
        if (c1014760cP9 == null || (map5 = c1014760cP9.LIZLLL) == null || !((HashMap) map5).containsKey("req_total") || (str2 = (String) ((HashMap) c1014760cP9.LIZLLL).get("req_total")) == null) {
            str2 = "";
        }
        if (c1014760cP9 == null || (map4 = c1014760cP9.LIZLLL) == null || !((HashMap) map4).containsKey("response_content_length") || (str3 = (String) ((HashMap) c1014760cP9.LIZLLL).get("response_content_length")) == null) {
            str3 = "";
        }
        if (c1014760cP9 == null || (map3 = c1014760cP9.LIZLLL) == null || !((HashMap) map3).containsKey("before_req") || (str4 = (String) ((HashMap) c1014760cP9.LIZLLL).get("before_req")) == null) {
            str4 = "";
        }
        if (c1014760cP9 != null && (map2 = c1014760cP9.LIZLLL) != null && ((HashMap) map2).containsKey("after_req") && (str5 = (String) ((HashMap) c1014760cP9.LIZLLL).get("after_req")) != null) {
            str6 = str5;
        }
        C1906330zbA.LJIIIIZZ(poiChainDurationMonitor, str2, str3, str4, str6, map, ditoPageInfo);
        LIZLLL.remove(str);
        LIZJ.remove(str);
    }
}
