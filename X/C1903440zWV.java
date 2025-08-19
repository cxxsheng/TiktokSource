package X;

import com.bytedance.locallife.biz.fmp.PoiChainDurationMonitor;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0zWV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1903440zWV {
    public static final C1903440zWV LIZ = new C1903440zWV();
    public static final ThreadLocal<String> LIZIZ = new ThreadLocal<>();
    public static final Map<String, PoiChainDurationMonitor> LIZJ = new LinkedHashMap();
    public static final Map<String, C1014760cP9> LIZLLL = new LinkedHashMap();
    public static final Map<String, HashMap<String, String>> LJ = new LinkedHashMap();

    public static String LIZIZ() {
        return LIZIZ.get();
    }

    public static void LIZ() {
        Map<String, PoiChainDurationMonitor> map = LIZJ;
        TypeIntrinsics.asMutableMap(map).remove(LIZIZ());
        Map<String, C1014760cP9> map2 = LIZLLL;
        TypeIntrinsics.asMutableMap(map2).remove(LIZIZ());
        Map<String, HashMap<String, String>> map3 = LJ;
        TypeIntrinsics.asMutableMap(map3).remove(LIZIZ());
        LIZIZ.remove();
    }

    public static void LIZJ(PoiChainDurationMonitor durationMonitor, C1014760cP9 c1014760cP9) {
        boolean z;
        String str;
        String str2;
        String str3;
        Map<String, String> map;
        String str4;
        Map<String, String> map2;
        Map<String, String> map3;
        Map<String, String> map4;
        if (c1014760cP9 != null && (map4 = c1014760cP9.LIZLLL) != null && ((HashMap) map4).containsKey("req_total")) {
            z = true;
        } else {
            z = false;
        }
        String str5 = "";
        if (!z || (str = (String) ((HashMap) c1014760cP9.LIZLLL).get("req_total")) == null) {
            str = "";
        }
        if (c1014760cP9 == null || (map3 = c1014760cP9.LIZLLL) == null || !((HashMap) map3).containsKey("response_content_length") || (str2 = (String) ((HashMap) c1014760cP9.LIZLLL).get("response_content_length")) == null) {
            str2 = "";
        }
        if (c1014760cP9 == null || (map2 = c1014760cP9.LIZLLL) == null || !((HashMap) map2).containsKey("before_req") || (str3 = (String) ((HashMap) c1014760cP9.LIZLLL).get("before_req")) == null) {
            str3 = "";
        }
        if (c1014760cP9 != null && (map = c1014760cP9.LIZLLL) != null && ((HashMap) map).containsKey("after_req") && (str4 = (String) ((HashMap) c1014760cP9.LIZLLL).get("after_req")) != null) {
            str5 = str4;
        }
        HashMap map5 = (HashMap) ((LinkedHashMap) LJ).get(LIZIZ());
        Intrinsics.checkNotNullParameter(durationMonitor, "durationMonitor");
        C1906330zbA.LJIIIIZZ(durationMonitor, str, str2, str3, str5, map5, null);
        LIZ();
    }
}
