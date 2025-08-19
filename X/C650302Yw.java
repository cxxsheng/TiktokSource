package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.playlet.uimodule.utils.JsbGsonList;
import com.ss.android.ugc.aweme.playlet.uimodule.utils.JsbGsonMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Yw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C650302Yw {
    public static final Object LIZ(JsonElement jsonElement) {
        if (jsonElement instanceof JsonNull) {
            return null;
        }
        if (jsonElement instanceof JsonObject) {
            JsonObject jsonObject = (JsonObject) jsonElement;
            Intrinsics.checkNotNullParameter(jsonObject, "<this>");
            return new JsbGsonMap(jsonObject);
        }
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = (JsonArray) jsonElement;
            Intrinsics.checkNotNullParameter(jsonArray, "<this>");
            return new JsbGsonList(jsonArray);
        }
        if (jsonElement instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement;
            if (jsonPrimitive.isBoolean()) {
                return Boolean.valueOf(jsonPrimitive.getAsBoolean());
            }
            if (!jsonPrimitive.isNumber() && !jsonPrimitive.isString()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unknown JsonPrimitive type: ");
                sb.append(jsonElement.getClass().getCanonicalName());
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
            return jsonPrimitive.getAsString();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Unknown JsonElement type: ");
        sb2.append(jsonElement.getClass().getCanonicalName());
        throw new IllegalStateException(StringBuilderCache.release(sb2));
    }
}
