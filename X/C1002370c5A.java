package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0c5A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1002370c5A {
    public static final void LIZJ(Map map, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (map.get(obj) == null) {
            map.put(obj, obj2);
        }
    }

    public static final void LIZ(String str, Object obj, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (str.length() != 0 && obj != null && !Intrinsics.areEqual(obj, "")) {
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
