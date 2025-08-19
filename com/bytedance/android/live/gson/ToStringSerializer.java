package com.bytedance.android.live.gson;

import com.google.gson.JsonElement;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;

/* loaded from: classes.dex */
public class ToStringSerializer implements JsonSerializer<Object> {
    @Override // com.google.gson.JsonSerializer
    public JsonElement serialize(Object obj, Type type, JsonSerializationContext jsonSerializationContext) {
        if (obj != null) {
            return jsonSerializationContext.serialize(obj.toString());
        }
        return jsonSerializationContext.serialize(null);
    }
}
