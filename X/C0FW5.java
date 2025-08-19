package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0FW5, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FW5 {
    @JvmStatic
    public static Map LIZ(C0FW4 c0fw4) {
        if (c0fw4 == null) {
            return null;
        }
        Map<String, Object> map = c0fw4.LIZ;
        if (map == null) {
            return new LinkedHashMap();
        }
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("responseObject", map));
    }
}
