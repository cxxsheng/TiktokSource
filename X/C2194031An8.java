package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1An8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194031An8 {
    public static Map LIZ(C2194041An9 orderRequest, Map eventContext) {
        Intrinsics.checkNotNullParameter(orderRequest, "orderRequest");
        Intrinsics.checkNotNullParameter(eventContext, "eventContext");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(eventContext);
        String str = orderRequest.LJ;
        if (str != null) {
            linkedHashMap.put("from_action", str);
        }
        String str2 = orderRequest.LJFF;
        if (str2 != null) {
            linkedHashMap.put("purchase_id", str2);
        }
        String str3 = orderRequest.LIZJ;
        if (str3 != null) {
            linkedHashMap.put("offer_id", str3);
        }
        String str4 = orderRequest.LIZLLL;
        if (str4 != null) {
            linkedHashMap.put("offer_type", str4);
        }
        if (orderRequest.LIZIZ != null) {
            float fIntValue = r0.intValue() / 1000000;
            linkedHashMap.put("order_value", Float.valueOf(fIntValue));
            linkedHashMap.put("purchase_value", Float.valueOf(fIntValue));
        }
        return linkedHashMap;
    }
}
