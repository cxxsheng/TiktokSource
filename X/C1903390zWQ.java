package X;

import com.ss.android.ugc.aweme.mob.PoiChainDurationMonitor;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0zWQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1903390zWQ {
    public static final C1903390zWQ LIZ = new C1903390zWQ();
    public static final ThreadLocal<String> LIZIZ = new ThreadLocal<>();
    public static final Map<String, PoiChainDurationMonitor> LIZJ = new LinkedHashMap();
    public static final Map<String, C0H2R> LIZLLL = new LinkedHashMap();
    public static final Map<String, HashMap<String, String>> LJ = new LinkedHashMap();

    public static String LIZIZ() {
        return LIZIZ.get();
    }

    public static void LIZ() {
        Map<String, PoiChainDurationMonitor> map = LIZJ;
        TypeIntrinsics.asMutableMap(map).remove(LIZIZ());
        Map<String, C0H2R> map2 = LIZLLL;
        TypeIntrinsics.asMutableMap(map2).remove(LIZIZ());
        Map<String, HashMap<String, String>> map3 = LJ;
        TypeIntrinsics.asMutableMap(map3).remove(LIZIZ());
        LIZIZ.remove();
    }

    public static void LIZJ(PoiChainDurationMonitor poiChainDurationMonitor, C0H2R c0h2r) {
        boolean z;
        String str;
        String str2;
        String str3;
        Map<String, String> map;
        String str4;
        Map<String, String> map2;
        Map<String, String> map3;
        Map<String, String> map4;
        if (c0h2r != null && (map4 = c0h2r.LIZLLL) != null && ((HashMap) map4).containsKey("req_total")) {
            z = true;
        } else {
            z = false;
        }
        String str5 = "";
        if (!z || (str = (String) ((HashMap) c0h2r.LIZLLL).get("req_total")) == null) {
            str = "";
        }
        if (c0h2r == null || (map3 = c0h2r.LIZLLL) == null || !((HashMap) map3).containsKey("response_content_length") || (str2 = (String) ((HashMap) c0h2r.LIZLLL).get("response_content_length")) == null) {
            str2 = "";
        }
        if (c0h2r == null || (map2 = c0h2r.LIZLLL) == null || !((HashMap) map2).containsKey("before_req") || (str3 = (String) ((HashMap) c0h2r.LIZLLL).get("before_req")) == null) {
            str3 = "";
        }
        if (c0h2r != null && (map = c0h2r.LIZLLL) != null && ((HashMap) map).containsKey("after_req") && (str4 = (String) ((HashMap) c0h2r.LIZLLL).get("after_req")) != null) {
            str5 = str4;
        }
        C1906320zb9.LJIIIZ(poiChainDurationMonitor, str, str2, str3, str5, (HashMap) ((LinkedHashMap) LJ).get(LIZIZ()));
        LIZ();
    }
}
