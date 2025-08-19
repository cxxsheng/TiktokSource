package com.bytedance.android.live.network.gson;

import X.C288390BBy;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;

/* loaded from: classes25.dex */
public class BaseListResponseTypeAdapter extends AbsJsonDeserializer<C288390BBy> {
    public BaseListResponseTypeAdapter(Gson gson) {
        super(gson);
    }

    @Override // com.google.gson.JsonDeserializer
    public final Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        C288390BBy c288390BBy = (C288390BBy) GsonProtectorUtils.fromJson(this.LIZ, jsonElement, type);
        if (c288390BBy.LIZ != 0) {
            c288390BBy.LIZLLL = (RequestError) GsonProtectorUtils.fromJson(this.LIZ, jsonElement.getAsJsonObject().get("data"), RequestError.class);
        }
        return c288390BBy;
    }
}
