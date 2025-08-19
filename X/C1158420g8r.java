package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0g8r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1158420g8r {
    @JvmStatic
    public static Map LIZ(C1158440g8t c1158440g8t) {
        Integer num = c1158440g8t.LIZ;
        if (num != null) {
            num.intValue();
            if (c1158440g8t.LIZJ != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int i = c1158440g8t.LIZ;
                if (i == null) {
                    i = -1;
                }
                linkedHashMap.put("http_code", i);
                Object linkedHashMap2 = c1158440g8t.LIZJ;
                if (linkedHashMap2 == null) {
                    linkedHashMap2 = new LinkedHashMap();
                }
                linkedHashMap.put("response", linkedHashMap2);
                Map<String, ? extends Object> map = c1158440g8t.LIZIZ;
                if (map != null) {
                    linkedHashMap.put("header", map);
                }
                linkedHashMap.put("prefetch_status", c1158440g8t.LIZLLL.name());
                return linkedHashMap;
            }
            return null;
        }
        return null;
    }
}
