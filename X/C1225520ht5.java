package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import java.util.Set;

/* renamed from: X.0ht5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1225520ht5 {
    public static final Gson LIZ = new Gson();
    public static final JsonParser LIZIZ = new JsonParser();

    public static boolean LIZ(JsonArray jsonArray, JsonArray jsonArray2) {
        if (jsonArray.size() != jsonArray2.size()) {
            return false;
        }
        for (int i = 0; i < jsonArray.size(); i++) {
            boolean z = false;
            for (int i2 = 0; i2 < jsonArray2.size(); i2++) {
                if (LIZIZ(jsonArray.get(i), jsonArray2.get(i2))) {
                    z = true;
                }
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    public static boolean LIZJ(String str, String str2) {
        if (str == null) {
            if (str2 == null) {
                return true;
            }
            return false;
        }
        if (str.equals(str2)) {
            return true;
        }
        JsonParser jsonParser = LIZIZ;
        JsonElement jsonElement = GsonProtectorUtils.parse(jsonParser, str);
        JsonElement jsonElement2 = GsonProtectorUtils.parse(jsonParser, str2);
        Gson gson = LIZ;
        if (GsonProtectorUtils.toJson(gson, jsonElement).equals(GsonProtectorUtils.toJson(gson, jsonElement2))) {
            return true;
        }
        return LIZIZ(jsonElement, jsonElement2);
    }

    public static boolean LIZIZ(JsonElement jsonElement, JsonElement jsonElement2) {
        if (jsonElement.isJsonObject() && jsonElement2.isJsonObject()) {
            JsonObject jsonObject = (JsonObject) jsonElement;
            JsonObject jsonObject2 = (JsonObject) jsonElement2;
            Set<String> setKeySet = jsonObject.keySet();
            if (setKeySet.equals(jsonObject2.keySet())) {
                for (String str : setKeySet) {
                    if (!LIZIZ(jsonObject.get(str), jsonObject2.get(str))) {
                    }
                }
                return true;
            }
            return false;
        }
        if (jsonElement.isJsonArray() && jsonElement2.isJsonArray()) {
            return LIZ((JsonArray) jsonElement, (JsonArray) jsonElement2);
        }
        if (jsonElement.isJsonPrimitive() && jsonElement2.isJsonPrimitive()) {
            return ((JsonPrimitive) jsonElement).equals(jsonElement2);
        }
        if (jsonElement.isJsonNull() && jsonElement2.isJsonNull()) {
            return true;
        }
        return false;
    }
}
