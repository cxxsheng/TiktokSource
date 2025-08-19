package X;

import com.bytedance.commerce.base.string.StringUtilKt;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0O2e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C617090O2e {
    public static final void LIZ(Map<String, String> map, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (jSONObject == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObject.optString(next);
            if (StringUtilKt.isNotNullOrEmpty(strOptString) && strOptString != null) {
                Intrinsics.checkNotNull(next);
                map.put(next, strOptString);
            }
        }
    }

    public static final void LIZIZ(JSONObject jSONObject, Map<String, String> map) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public static final void LIZJ(String str, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        JSONObject jSONObjectLJ = C1027390cjW.LJ(str);
        if (jSONObjectLJ == null) {
            return;
        }
        Iterator<String> itKeys = jSONObjectLJ.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!jSONObject.has(next)) {
                jSONObject.put(next, jSONObjectLJ.optString(next));
            }
        }
    }
}
