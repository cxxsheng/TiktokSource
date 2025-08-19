package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KR5, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KR5 {
    @JvmStatic
    public static Map LIZ(C0KR6 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Integer num = data.LIZ;
        if (num == null) {
            return null;
        }
        num.intValue();
        if (data.LIZLLL == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Integer num2 = data.LIZ;
        Intrinsics.checkNotNull(num2);
        linkedHashMap.put("httpCode", num2);
        Object obj = data.LIZLLL;
        Intrinsics.checkNotNull(obj);
        linkedHashMap.put("response", obj);
        Map<String, ? extends Object> map = data.LIZJ;
        if (map != null) {
            linkedHashMap.put("header", map);
        }
        String str = data.LJ;
        if (str != null) {
            linkedHashMap.put("rawResponse", str);
        }
        String str2 = data.LJFF;
        if (str2 != null) {
            linkedHashMap.put("responseType", str2);
        }
        Integer num3 = data.LIZIZ;
        if (num3 != null) {
            linkedHashMap.put("clientCode", Integer.valueOf(num3.intValue()));
        }
        return linkedHashMap;
    }
}
