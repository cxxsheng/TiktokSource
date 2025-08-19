package X;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0nCj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1429900nCj {
    @JvmStatic
    public static String LIZ(JsonObject jsonObject) {
        String asString;
        String asString2;
        if (jsonObject == null) {
            return "application/x-www-form-urlencoded";
        }
        JsonElement jsonElement = jsonObject.get("Content-Type");
        if (jsonElement != null && (asString2 = jsonElement.getAsString()) != null) {
            return asString2;
        }
        JsonElement jsonElement2 = jsonObject.get("content-type");
        if (jsonElement2 == null || (asString = jsonElement2.getAsString()) == null) {
            return "application/x-www-form-urlencoded";
        }
        return asString;
    }
}
