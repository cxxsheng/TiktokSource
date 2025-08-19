package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E4T, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E4T {
    public static final Map<String, String> LIZ = new LinkedHashMap();
    public static final Map<String, Map<String, Long>> LIZIZ = new LinkedHashMap();

    public static void LIZIZ(String business) {
        Intrinsics.checkNotNullParameter(business, "business");
        LIZ.put(business, C0E5M.LIZ.create(business));
        LIZIZ.put(business, new LinkedHashMap());
    }

    public static void LIZJ(String business) {
        Intrinsics.checkNotNullParameter(business, "business");
        String str = (String) ((LinkedHashMap) LIZ).get(business);
        if (str != null) {
            Map map = (Map) ((LinkedHashMap) LIZIZ).get(business);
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
            LIZ.remove(business);
            LIZIZ.remove(business);
        }
    }

    public static void LIZ(long j, String business, String key) {
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(key, "key");
        Map map = (Map) ((LinkedHashMap) LIZIZ).get(business);
        if (map != null && map.get(key) == null) {
            map.put(key, Long.valueOf(j));
        }
    }
}
