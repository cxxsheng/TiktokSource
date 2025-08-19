package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KRX, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KRX {
    @JvmStatic
    public static Map LIZ(C0KRV data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Integer num = data.LIZ;
        if (num != null) {
            linkedHashMap.put("httpCode", Integer.valueOf(num.intValue()));
        }
        String str = data.LIZLLL;
        if (str != null) {
            linkedHashMap.put("filePath", str);
        }
        Map<String, ? extends Object> map = data.LIZJ;
        if (map != null) {
            linkedHashMap.put("header", map);
        }
        Integer num2 = data.LIZIZ;
        if (num2 != null) {
            linkedHashMap.put("clientCode", Integer.valueOf(num2.intValue()));
        }
        return linkedHashMap;
    }
}
