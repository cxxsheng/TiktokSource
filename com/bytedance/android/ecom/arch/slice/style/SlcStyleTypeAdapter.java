package com.bytedance.android.ecom.arch.slice.style;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SlcStyleTypeAdapter implements JsonDeserializer<SlcStyle>, JsonSerializer<SlcStyle> {
    @Override // com.google.gson.JsonDeserializer
    public final SlcStyle deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        if (!jsonElement.isJsonObject()) {
            return null;
        }
        Object objDeserialize = jsonDeserializationContext.deserialize(jsonElement.getAsJsonObject(), new TypeToken<HashMap<String, Object>>() { // from class: X.01ii
        }.getType());
        Intrinsics.checkExpressionValueIsNotNull(objDeserialize, "context.deserialize(\n   …ny?>>() {}.type\n        )");
        return new SlcStyle((HashMap) objDeserialize);
    }

    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(SlcStyle slcStyle, Type type, JsonSerializationContext jsonSerializationContext) {
        SlcStyle slcStyle2 = slcStyle;
        if (slcStyle2 != null && slcStyle2.getAttrs() != null) {
            JsonObject jsonObject = new JsonObject();
            for (Map.Entry<String, Object> entry : slcStyle2.getAttrs().entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value == null) {
                    jsonObject.add(key, JsonNull.INSTANCE);
                } else {
                    jsonObject.add(key, jsonSerializationContext.serialize(value));
                }
            }
            return jsonObject;
        }
        return new JsonObject();
    }
}
