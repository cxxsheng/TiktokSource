package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KSX, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KSX {
    @JvmStatic
    public static Map LIZ(C0KSW data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = data.LIZIZ;
        if (str != null) {
            linkedHashMap.put("uri", str);
        }
        String str2 = data.LIZ;
        if (str2 != null) {
            linkedHashMap.put("url", str2);
        }
        Map<String, ? extends Object> map = data.LJ;
        if (map != null) {
            linkedHashMap.put("response", map);
        }
        Integer num = data.LIZJ;
        if (num != null) {
            linkedHashMap.put("httpCode", Integer.valueOf(num.intValue()));
        }
        Integer num2 = data.LIZLLL;
        if (num2 != null) {
            linkedHashMap.put("clientCode", Integer.valueOf(num2.intValue()));
        }
        return linkedHashMap;
    }
}
