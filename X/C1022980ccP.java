package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ccP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1022980ccP {
    public static final <K, V> V LIZJ(Map<K, V> map, K k, V v) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        V v2 = map.get(k);
        if (v2 == null) {
            return map.put(k, v);
        }
        return v2;
    }

    public static final void LIZ(String str, Object obj, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (str != null && str.length() != 0 && obj != null && !Intrinsics.areEqual(obj, "")) {
            jSONObject.put(str, obj);
        }
    }

    public static final void LIZIZ(String str, String str2, Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            map.put(str, str2);
        }
    }
}
