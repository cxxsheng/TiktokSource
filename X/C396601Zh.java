package X;

import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01Zh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C396601Zh {
    public static final Map<String, Object> LIZ(JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object map = jSONObject.get(next);
            if (map instanceof JSONArray) {
                map = JsonExtKt.toList((JSONArray) map);
            } else if (map instanceof JSONObject) {
                map = JsonExtKt.toMap((JSONObject) map);
            }
            linkedHashMap.put(next, map);
        }
        return linkedHashMap;
    }
}
