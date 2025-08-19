package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KZ3, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KZ3 {
    @JvmStatic
    public static Map LIZ(C0KZ1 c0kz1) {
        Integer num = c0kz1.LIZ;
        if (num != null) {
            num.intValue();
            if (c0kz1.LIZJ != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Integer num2 = c0kz1.LIZ;
                if (num2 == null) {
                    Intrinsics.throwNpe();
                }
                linkedHashMap.put("httpCode", num2);
                Map<String, ? extends Object> map = c0kz1.LIZJ;
                if (map == null) {
                    Intrinsics.throwNpe();
                }
                linkedHashMap.put("response", map);
                Map<String, ? extends Object> map2 = c0kz1.LIZIZ;
                if (map2 != null) {
                    linkedHashMap.put("header", map2);
                }
                String str = c0kz1.LIZLLL;
                if (str != null) {
                    linkedHashMap.put("rawResponse", str);
                }
                return linkedHashMap;
            }
            return null;
        }
        return null;
    }
}
