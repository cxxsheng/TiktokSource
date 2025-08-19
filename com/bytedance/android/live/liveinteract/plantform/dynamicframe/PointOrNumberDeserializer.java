package com.bytedance.android.live.liveinteract.plantform.dynamicframe;

import X.C2261808mr;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class PointOrNumberDeserializer implements JsonDeserializer<Object> {
    @Override // com.google.gson.JsonDeserializer
    public final Object deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Intrinsics.checkNotNullParameter(context, "context");
        if (json.isJsonObject()) {
            return context.deserialize(json, C2261808mr.class);
        }
        if (json.isJsonPrimitive()) {
            return json.getAsNumber();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unexpected JSON type: ");
        sb.append(json.getClass());
        throw new JsonParseException(StringBuilderCache.release(sb));
    }
}
