package X;

import com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo;
import com.bytedance.locallife.service.LocalLifePoiMonitorService;
import com.ss.android.ugc.aweme.mob.PoiChainDurationMonitor;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0zWM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1903350zWM {
    public static final C1903350zWM LIZ = new C1903350zWM();
    public static final Map<String, PoiChainDurationMonitor> LIZIZ = new LinkedHashMap();
    public static final Map<String, C0H2R> LIZJ = new LinkedHashMap();
    public static final ThreadLocal<String> LIZLLL = new ThreadLocal<>();
    public static final Map<String, HashMap<String, String>> LJ = new LinkedHashMap();
    public static String LJFF = "";
    public static Long LJI;
    public static Long LJII;

    public static void LIZIZ() {
        if (C1489230okQ.LIZ()) {
            LocalLifePoiMonitorService.LJIIIIZZ().LIZJ();
        } else {
            LJI = null;
        }
    }

    public static void LIZ(String str, PoiChainDurationMonitor poiChainDurationMonitor, C0H2R c0h2r, DitoPageInfo ditoPageInfo) {
        boolean z;
        String str2;
        String str3;
        String str4;
        Map<String, String> map;
        String str5;
        Map<String, String> map2;
        Map<String, String> map3;
        Map<String, String> map4;
        poiChainDurationMonitor.LJFF("sub_page", LJFF);
        if (c0h2r != null && (map4 = c0h2r.LIZLLL) != null && ((HashMap) map4).containsKey("req_total")) {
            z = true;
        } else {
            z = false;
        }
        String str6 = "";
        if (!z || (str2 = (String) ((HashMap) c0h2r.LIZLLL).get("req_total")) == null) {
            str2 = "";
        }
        if (c0h2r == null || (map3 = c0h2r.LIZLLL) == null || !((HashMap) map3).containsKey("response_content_length") || (str3 = (String) ((HashMap) c0h2r.LIZLLL).get("response_content_length")) == null) {
            str3 = "";
        }
        if (c0h2r == null || (map2 = c0h2r.LIZLLL) == null || !((HashMap) map2).containsKey("before_req") || (str4 = (String) ((HashMap) c0h2r.LIZLLL).get("before_req")) == null) {
            str4 = "";
        }
        if (c0h2r != null && (map = c0h2r.LIZLLL) != null && ((HashMap) map).containsKey("after_req") && (str5 = (String) ((HashMap) c0h2r.LIZLLL).get("after_req")) != null) {
            str6 = str5;
        }
        Map<String, HashMap<String, String>> map5 = LJ;
        C1906320zb9.LJIIJ(poiChainDurationMonitor, str2, str3, str4, str6, (HashMap) ((LinkedHashMap) map5).get(str), ditoPageInfo);
        LIZJ.remove(str);
        LIZIZ.remove(str);
        map5.remove(str);
    }
}
