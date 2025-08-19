package X;

import com.bytedance.locallife.biz.fmp.PoiChainDurationMonitor;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zWJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1903320zWJ {
    public static final C1903320zWJ LIZ = new C1903320zWJ();
    public static final Map<String, PoiChainDurationMonitor> LIZIZ = new LinkedHashMap();
    public static final Map<String, C1014760cP9> LIZJ = new LinkedHashMap();
    public static final ThreadLocal<String> LIZLLL = new ThreadLocal<>();
    public static final Map<String, HashMap<String, String>> LJ = new LinkedHashMap();
    public static String LJFF = "";
    public static Long LJI;
    public static Long LJII;
    public static Long LJIIIIZZ;
    public static Long LJIIIZ;
    public static Long LJIIJ;

    public static void LIZLLL(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        LIZLLL.set(uuid);
    }

    public final synchronized void LIZIZ(PoiChainDurationMonitor poiChainDurationMonitor, DitoPageInfo ditoPageInfo) {
        Intrinsics.checkNotNullParameter(poiChainDurationMonitor, "poiChainDurationMonitor");
        String str = poiChainDurationMonitor.LIZ;
        Map<String, C1014760cP9> map = LIZJ;
        if (map.containsKey(str)) {
            LIZJ(str, poiChainDurationMonitor, (C1014760cP9) ((LinkedHashMap) map).get(str), ditoPageInfo);
        } else {
            LIZIZ.put(str, poiChainDurationMonitor);
        }
    }

    public static void LIZJ(String str, PoiChainDurationMonitor poiChainDurationMonitor, C1014760cP9 c1014760cP9, DitoPageInfo ditoPageInfo) {
        boolean z;
        String str2;
        String str3;
        String str4;
        Map<String, String> map;
        String str5;
        Map<String, String> map2;
        Map<String, String> map3;
        Map<String, String> map4;
        poiChainDurationMonitor.LJII("sub_page", LJFF);
        if (c1014760cP9 != null && (map4 = c1014760cP9.LIZLLL) != null && ((HashMap) map4).containsKey("req_total")) {
            z = true;
        } else {
            z = false;
        }
        String str6 = "";
        if (!z || (str2 = (String) ((HashMap) c1014760cP9.LIZLLL).get("req_total")) == null) {
            str2 = "";
        }
        if (c1014760cP9 == null || (map3 = c1014760cP9.LIZLLL) == null || !((HashMap) map3).containsKey("response_content_length") || (str3 = (String) ((HashMap) c1014760cP9.LIZLLL).get("response_content_length")) == null) {
            str3 = "";
        }
        if (c1014760cP9 == null || (map2 = c1014760cP9.LIZLLL) == null || !((HashMap) map2).containsKey("before_req") || (str4 = (String) ((HashMap) c1014760cP9.LIZLLL).get("before_req")) == null) {
            str4 = "";
        }
        if (c1014760cP9 != null && (map = c1014760cP9.LIZLLL) != null && ((HashMap) map).containsKey("after_req") && (str5 = (String) ((HashMap) c1014760cP9.LIZLLL).get("after_req")) != null) {
            str6 = str5;
        }
        Map<String, HashMap<String, String>> map5 = LJ;
        C1906330zbA.LJIIIIZZ(poiChainDurationMonitor, str2, str3, str4, str6, (HashMap) ((LinkedHashMap) map5).get(str), ditoPageInfo);
        LIZJ.remove(str);
        LIZIZ.remove(str);
        map5.remove(str);
    }

    public final synchronized void LIZ(String str, C1014760cP9 poiDurationMonitor, HashMap<String, String> params, String subPage, DitoPageInfo ditoPageInfo, String str2, String str3) {
        Intrinsics.checkNotNullParameter(poiDurationMonitor, "poiDurationMonitor");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(subPage, "subPage");
        LJFF = subPage;
        if (str == null) {
            return;
        }
        LJ.put(str, params);
        Map<String, PoiChainDurationMonitor> map = LIZIZ;
        if (map.containsKey(str)) {
            PoiChainDurationMonitor poiChainDurationMonitor = (PoiChainDurationMonitor) ((LinkedHashMap) map).get(str);
            if (poiChainDurationMonitor != null) {
                if (str2 != null) {
                    poiChainDurationMonitor.LIZ("server_trace", str2);
                }
                if (str3 != null) {
                    poiChainDurationMonitor.LIZ("network_detail_time", str3);
                }
                LIZJ(str, poiChainDurationMonitor, poiDurationMonitor, ditoPageInfo);
            }
        } else {
            LIZJ.put(str, poiDurationMonitor);
        }
    }
}
