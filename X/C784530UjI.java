package X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0UjI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784530UjI {
    public static final JSONObject LIZJ(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        return new JSONObject(map);
    }

    public static final Map<String, String> LIZ(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Iterator<String> itKeys = jSONObject.keys();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObject.optString(next);
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() > 0) {
                linkedHashMap.put(next, strOptString);
            }
        }
        return MapsKt__MapsKt.toMap(linkedHashMap);
    }

    public static final <V> JSONObject LIZIZ(Pair<String, ? extends V>... entries) throws JSONException {
        Intrinsics.checkNotNullParameter(entries, "entries");
        JSONObject jSONObject = new JSONObject();
        for (Pair<String, ? extends V> pair : entries) {
            jSONObject.put(pair.getFirst(), pair.getSecond());
        }
        return jSONObject;
    }
}
