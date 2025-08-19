package X;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import java.util.Map;

/* renamed from: X.02jA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C710102jA {
    public static final JsonParser LIZ = new JsonParser();

    static {
        new Gson();
    }

    public static boolean LIZ(JsonElement jsonElement, JsonElement jsonElement2, JsonElement jsonElement3) {
        Class<?> cls;
        Class<?> cls2;
        Class<?> cls3;
        Class<?> cls4 = null;
        if (jsonElement instanceof JsonObject) {
            JsonObject jsonObject = (JsonObject) jsonElement;
            if ((jsonElement2 instanceof JsonObject) && (jsonElement3 instanceof JsonObject)) {
                for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                    JsonElement value = entry.getValue();
                    JsonObject jsonObject2 = (JsonObject) jsonElement2;
                    if (jsonObject2.has(entry.getKey()) && !LIZ(value, jsonObject2.get(entry.getKey()), ((JsonObject) jsonElement3).get(entry.getKey()))) {
                        return false;
                    }
                }
                return true;
            }
            if (jsonElement2 == null) {
                cls3 = null;
            } else {
                cls3 = jsonElement2.getClass();
            }
            if (jsonElement3 != null) {
                cls4 = jsonElement3.getClass();
            }
            return C709902j8.LIZ(cls4, cls3);
        }
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = (JsonArray) jsonElement;
            if ((jsonElement2 instanceof JsonArray) && (jsonElement3 instanceof JsonArray)) {
                JsonArray jsonArray2 = (JsonArray) jsonElement2;
                JsonArray jsonArray3 = (JsonArray) jsonElement3;
                if (jsonArray2.size() != jsonArray3.size()) {
                    return false;
                }
                if (jsonArray.size() == jsonArray2.size()) {
                    int size = jsonArray.size();
                    for (int i = 0; i < size; i++) {
                        if (!LIZ(jsonArray.get(i), jsonArray2.get(i), jsonArray3.get(i))) {
                            return false;
                        }
                    }
                    return true;
                }
                return true;
            }
            if (jsonElement2 == null) {
                cls2 = null;
            } else {
                cls2 = jsonElement2.getClass();
            }
            if (jsonElement3 != null) {
                cls4 = jsonElement3.getClass();
            }
            return C709902j8.LIZ(cls4, cls2);
        }
        if (jsonElement instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement;
            if ((jsonElement2 instanceof JsonPrimitive) && (jsonElement3 instanceof JsonPrimitive)) {
                if (jsonPrimitive.isString() && ((JsonPrimitive) jsonElement2).isString() && !jsonElement2.equals(jsonPrimitive)) {
                    return ((JsonPrimitive) jsonElement3).isString();
                }
                return jsonElement2.equals(jsonElement3);
            }
            if (jsonElement2 == null) {
                cls = null;
            } else {
                cls = jsonElement2.getClass();
            }
            if (jsonElement3 != null) {
                cls4 = jsonElement3.getClass();
            }
            return C709902j8.LIZ(cls4, cls);
        }
        return jsonElement2.equals(jsonElement3);
    }
}
