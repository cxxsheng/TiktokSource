package X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01Zf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C396401Zf {
    public static final List<Object> LIZ(JSONArray jSONArray) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object objLIZIZ = jSONArray.get(i);
            if (objLIZIZ instanceof JSONArray) {
                objLIZIZ = LIZ((JSONArray) objLIZIZ);
            } else if (objLIZIZ instanceof JSONObject) {
                objLIZIZ = LIZIZ((JSONObject) objLIZIZ);
            }
            Intrinsics.checkNotNull(objLIZIZ);
            arrayList.add(objLIZIZ);
        }
        return arrayList;
    }

    public static final Map<String, Object> LIZIZ(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objLIZIZ = jSONObject.get(next);
            if (objLIZIZ instanceof JSONArray) {
                objLIZIZ = LIZ((JSONArray) objLIZIZ);
            } else if (objLIZIZ instanceof JSONObject) {
                objLIZIZ = LIZIZ((JSONObject) objLIZIZ);
            }
            map.put(next, objLIZIZ);
        }
        return map;
    }
}
