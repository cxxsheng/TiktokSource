package X;

import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Zpz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C916080Zpz {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LIZ(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(obj);
        Intrinsics.checkNotNullExpressionValue(jSONObjectAnyToJSONObject, "anyToJSONObject(...)");
        return jSONObjectAnyToJSONObject;
    }

    public static String LIZIZ(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        return GsonProtectorUtils.toJson(new Gson(), obj);
    }

    public static List LIZJ(JSONArray jSONArray) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object objLIZLLL = jSONArray.get(i);
            if (objLIZLLL instanceof JSONArray) {
                objLIZLLL = LIZJ((JSONArray) objLIZLLL);
            } else if (objLIZLLL instanceof JSONObject) {
                objLIZLLL = LIZLLL((JSONObject) objLIZLLL);
            }
            Intrinsics.checkNotNull(objLIZLLL);
            arrayList.add(objLIZLLL);
        }
        return arrayList;
    }

    public static Map LIZLLL(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objLIZLLL = jSONObject.get(next);
            if (objLIZLLL instanceof JSONArray) {
                objLIZLLL = LIZJ((JSONArray) objLIZLLL);
            } else if (objLIZLLL instanceof JSONObject) {
                objLIZLLL = LIZLLL((JSONObject) objLIZLLL);
            }
            map.put(next, objLIZLLL);
        }
        return map;
    }
}
