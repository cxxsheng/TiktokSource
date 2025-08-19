package com.bytedance.android.live.profit.dress;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class DressModelWrapperJsonAdapter implements JsonDeserializer<DressModelWrapper>, JsonSerializer<DressModelWrapper> {
    @Override // com.google.gson.JsonDeserializer
    public final DressModelWrapper deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objDeserialize = context.deserialize(json, IDressModel.class);
        Intrinsics.checkNotNullExpressionValue(objDeserialize, "deserialize(...)");
        return new DressModelWrapper((IDressModel) objDeserialize, null, json.getAsJsonObject());
    }

    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(DressModelWrapper dressModelWrapper, Type typeOfSrc, JsonSerializationContext context) {
        DressModelWrapper src = dressModelWrapper;
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(typeOfSrc, "typeOfSrc");
        Intrinsics.checkNotNullParameter(context, "context");
        JsonObject json = src.getJson();
        if (json == null) {
            JsonElement jsonElementSerialize = context.serialize(src.getDecoded());
            Intrinsics.checkNotNullExpressionValue(jsonElementSerialize, "serialize(...)");
            return jsonElementSerialize;
        }
        return json;
    }
}
