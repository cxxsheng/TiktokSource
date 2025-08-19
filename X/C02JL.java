package X;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

/* renamed from: X.02JL, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02JL {
    public static boolean LIZ(JsonObject jsonObject, String str, boolean z) {
        if (jsonObject != null && jsonObject.has(str)) {
            JsonElement jsonElement = jsonObject.get(str);
            if (jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isBoolean()) {
                return jsonElement.getAsBoolean();
            }
        }
        return z;
    }
}
