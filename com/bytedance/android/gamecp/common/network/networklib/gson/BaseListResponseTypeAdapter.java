package com.bytedance.android.gamecp.common.network.networklib.gson;

import X.C12J1;
import com.bytedance.android.gamecp.base.network.response.RequestError;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;

/* loaded from: classes35.dex */
public class BaseListResponseTypeAdapter extends AbsJsonDeserializer<C12J1> {
    public BaseListResponseTypeAdapter(Gson gson) {
        super(gson);
    }

    @Override // com.google.gson.JsonDeserializer
    public final Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        C12J1 c12j1 = (C12J1) GsonProtectorUtils.fromJson(this.LIZ, jsonElement, type);
        if (c12j1.LIZ != 0) {
            c12j1.LIZLLL = (RequestError) GsonProtectorUtils.fromJson(this.LIZ, jsonElement.getAsJsonObject().get("data"), RequestError.class);
        }
        return c12j1;
    }
}
