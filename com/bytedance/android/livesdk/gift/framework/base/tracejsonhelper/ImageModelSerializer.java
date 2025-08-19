package com.bytedance.android.livesdk.gift.framework.base.tracejsonhelper;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;

/* loaded from: classes25.dex */
public final class ImageModelSerializer implements JsonSerializer<IImageModel> {
    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(IImageModel iImageModel, Type type, JsonSerializationContext jsonSerializationContext) {
        return new JsonObject();
    }
}
