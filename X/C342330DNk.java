package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DNk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C342330DNk {
    public static final Map<String, String> LIZ = new LinkedHashMap();
    public static final Map<String, Map<String, Long>> LIZIZ = new LinkedHashMap();

    public static void LIZIZ() {
        String str = (String) ((LinkedHashMap) LIZ).get("ec_perf_duration_mall_theme_feed");
        if (str != null) {
            Map map = (Map) ((LinkedHashMap) LIZIZ).get("ec_perf_duration_mall_theme_feed");
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(str);
                    if (interfaceC338530D8u != null) {
                        interfaceC338530D8u.LIZJ(((Number) entry.getValue()).longValue(), (String) entry.getKey());
                    }
                }
            }
            InterfaceC338530D8u interfaceC338530D8u2 = C0E5M.LIZ.get(str);
            if (interfaceC338530D8u2 != null) {
                interfaceC338530D8u2.report();
            }
            LIZ.remove("ec_perf_duration_mall_theme_feed");
            LIZIZ.remove("ec_perf_duration_mall_theme_feed");
        }
    }

    public static void LIZ(long j, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map map = (Map) ((LinkedHashMap) LIZIZ).get("ec_perf_duration_mall_theme_feed");
        if (map != null && map.get(key) == null) {
            map.put(key, Long.valueOf(j));
        }
    }
}
