package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02A7, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02A7 {
    public static final JSONObject LIZ(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        try {
            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(C02A8.LIZIZ(), obj);
            Intrinsics.checkNotNullExpressionValue(jSONObjectAnyToJSONObject, "{\n        FastJSONObject…il.getGson(), this)\n    }");
            return jSONObjectAnyToJSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.com.ut.JsonExtKt", "tjsonob", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public static final String LIZIZ(Object obj) {
        try {
            String strLIZJ = C02A8.LIZJ(obj);
            Intrinsics.checkNotNullExpressionValue(strLIZJ, "{\n        GsonUtil.toJson(this)\n    }");
            return strLIZJ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.com.ut.JsonExtKt", "tjsonstr", "java/lang/Exception", ProfileManager.VERSION);
            String strLIZJ2 = C02A8.LIZJ(JsonNull.INSTANCE);
            Intrinsics.checkNotNullExpressionValue(strLIZJ2, "{\n        GsonUtil.toJson(JsonNull.INSTANCE)\n    }");
            return strLIZJ2;
        }
    }

    public static final List<Object> LIZJ(JSONArray jSONArray) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object value = jSONArray.get(i);
            if (value instanceof JSONArray) {
                value = LIZJ((JSONArray) value);
            } else if (value instanceof JSONObject) {
                value = LIZLLL((JSONObject) value);
            }
            Intrinsics.checkNotNullExpressionValue(value, "value");
            arrayList.add(value);
        }
        return arrayList;
    }

    public static final HashMap<String, String> LJFF(JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        HashMap<String, String> map = new HashMap<>();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            Object obj = jSONObject.get(key);
            Intrinsics.checkNotNullExpressionValue(key, "key");
            map.put(key, obj.toString());
        }
        return map;
    }

    public static final Map<String, Object> LIZLLL(JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            Object value = jSONObject.get(key);
            if (value instanceof JSONArray) {
                value = LIZJ((JSONArray) value);
            } else if (value instanceof JSONObject) {
                value = LIZLLL((JSONObject) value);
            }
            Intrinsics.checkNotNullExpressionValue(key, "key");
            Intrinsics.checkNotNullExpressionValue(value, "value");
            map.put(key, value);
        }
        return map;
    }

    public static final Map<String, Object> LJ(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            Object value = jSONObject.get(key);
            if (value instanceof JSONArray) {
                value = LIZJ((JSONArray) value);
            } else if (value instanceof JSONObject) {
                value = LIZLLL((JSONObject) value);
            }
            Intrinsics.checkNotNullExpressionValue(key, "key");
            Intrinsics.checkNotNullExpressionValue(value, "value");
            linkedHashMap.put(key, value);
        }
        return linkedHashMap;
    }
}
