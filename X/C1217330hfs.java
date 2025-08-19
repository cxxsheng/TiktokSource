package X;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0hfs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1217330hfs {
    public static String LJ(JsonElement jsonElement) {
        if (jsonElement == null) {
            return "";
        }
        if (jsonElement instanceof JsonPrimitive) {
            String asString = jsonElement.getAsString();
            Intrinsics.checkNotNull(asString);
            return asString;
        }
        String string = jsonElement.toString();
        Intrinsics.checkNotNull(string);
        return string;
    }

    public static JSONArray LIZ(JsonElement jsonElement) {
        if (!(jsonElement instanceof JsonArray)) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<JsonElement> it = ((JsonArray) jsonElement).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            JsonElement next = it.next();
            if (next instanceof JsonObject) {
                jSONArray.put(LIZIZ(next));
            } else if (next instanceof JsonArray) {
                jSONArray.put(LIZ(next));
            } else if (next instanceof JsonPrimitive) {
                JsonPrimitive jsonPrimitive = (JsonPrimitive) next;
                if (jsonPrimitive.isBoolean()) {
                    jSONArray.put(jsonPrimitive.getAsBoolean());
                } else if (jsonPrimitive.isNumber()) {
                    jSONArray.put(jsonPrimitive.getAsNumber());
                } else if (jsonPrimitive.isString()) {
                    jSONArray.put(jsonPrimitive.getAsString());
                }
            }
        }
        return jSONArray;
    }

    public static JsonArray LIZJ(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        JsonArray jsonArray = new JsonArray();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object objOpt = jSONArray.opt(i);
            if (objOpt instanceof JSONObject) {
                jsonArray.add(LIZLLL((JSONObject) objOpt));
            } else if (objOpt instanceof JSONArray) {
                jsonArray.add(LIZJ((JSONArray) objOpt));
            } else if (objOpt != null) {
                jsonArray.add(new JsonPrimitive(objOpt.toString()));
            }
        }
        return jsonArray;
    }

    public static JsonObject LIZLLL(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        JsonObject jsonObject = new JsonObject();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if (objOpt instanceof JSONObject) {
                jsonObject.add(next, LIZLLL((JSONObject) objOpt));
            } else if (objOpt instanceof JSONArray) {
                jsonObject.add(next, LIZJ((JSONArray) objOpt));
            } else if (objOpt != null) {
                jsonObject.add(next, new JsonPrimitive(objOpt.toString()));
            }
        }
        return jsonObject;
    }

    public static JSONObject LIZIZ(JsonElement jsonElement) {
        if (jsonElement instanceof JsonPrimitive) {
            SearchJson searchJson = SearchJson.LIZ;
            String asString = jsonElement.getAsString();
            searchJson.getClass();
            return SearchJson.LJ(asString);
        }
        if (jsonElement instanceof JsonArray) {
            SearchJson.LIZ.getClass();
            return SearchJson.LIZ(null, jsonElement);
        }
        if (jsonElement instanceof JsonObject) {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, JsonElement> entry : ((JsonObject) jsonElement).entrySet()) {
                Intrinsics.checkNotNull(entry);
                String key = entry.getKey();
                JsonElement value = entry.getValue();
                if (value instanceof JsonPrimitive) {
                    SearchJson searchJson2 = SearchJson.LIZ;
                    String asString2 = value.getAsString();
                    searchJson2.getClass();
                    jSONObject = SearchJson.LJFF(jSONObject, key, asString2);
                } else if (value instanceof JsonArray) {
                    SearchJson searchJson3 = SearchJson.LIZ;
                    JSONArray jSONArrayLIZ = LIZ(value);
                    searchJson3.getClass();
                    jSONObject = SearchJson.LJFF(jSONObject, key, jSONArrayLIZ);
                } else if (value instanceof JsonObject) {
                    SearchJson searchJson4 = SearchJson.LIZ;
                    JSONObject jSONObjectLIZIZ = LIZIZ(value);
                    searchJson4.getClass();
                    jSONObject = SearchJson.LJFF(jSONObject, key, jSONObjectLIZIZ);
                }
            }
            return jSONObject;
        }
        return null;
    }
}
