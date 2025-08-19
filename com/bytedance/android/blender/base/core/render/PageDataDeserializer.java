package com.bytedance.android.blender.base.core.render;

import X.C01L9;
import X.C1899430zQ2;
import X.C616602Lx;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PageDataDeserializer implements JsonDeserializer<C616602Lx> {
    @Override // com.google.gson.JsonDeserializer
    public final C616602Lx deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        List list;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Intrinsics.checkNotNullParameter(context, "context");
        JsonObject asJsonObject = json.getAsJsonObject();
        JsonElement jsonElement = asJsonObject.get("global_info");
        if (jsonElement != null) {
            context.deserialize(jsonElement, C01L9.class);
        }
        JsonElement jsonElement2 = asJsonObject.get("operations");
        if (jsonElement2 != null) {
            list = (List) context.deserialize(jsonElement2, new TypeToken<List<? extends C1899430zQ2>>() { // from class: X.02Lw
            }.getType());
        } else {
            list = null;
        }
        JsonElement jsonElement3 = asJsonObject.get("extra_info");
        if (jsonElement3 != null) {
            jsonElement3.getAsString();
        }
        return new C616602Lx(list);
    }
}
