package com.bytedance.android.livelite.network;

import X.C1HD1;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;

/* loaded from: classes48.dex */
public class BaseListResponseTypeAdapter extends AbsJsonDeserializer<C1HD1> {
    @Override // com.google.gson.JsonDeserializer
    public final Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        C1HD1 c1hd1 = (C1HD1) GsonProtectorUtils.fromJson((Gson) null, jsonElement, type);
        if (c1hd1.LIZ != 0) {
            GsonProtectorUtils.fromJson((Gson) null, jsonElement.getAsJsonObject().get("data"), RequestError.class);
        }
        return c1hd1;
    }
}
