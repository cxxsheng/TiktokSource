package com.bytedance.android.livelite.network;

import X.C1HD0;
import X.C2358261HCz;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;

/* loaded from: classes48.dex */
public class ResponseTypeAdapter extends AbsJsonDeserializer<C1HD0> {
    @Override // com.google.gson.JsonDeserializer
    public final Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        C2358261HCz c2358261HCz = (C2358261HCz) GsonProtectorUtils.fromJson((Gson) null, jsonElement, type);
        if (c2358261HCz.LIZ != 0) {
            GsonProtectorUtils.fromJson((Gson) null, jsonElement.getAsJsonObject().get("data"), RequestError.class);
        }
        return c2358261HCz;
    }
}
