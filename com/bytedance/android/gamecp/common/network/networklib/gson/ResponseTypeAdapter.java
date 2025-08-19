package com.bytedance.android.gamecp.common.network.networklib.gson;

import X.C19759312Cm;
import X.C19759412Cn;
import com.bytedance.android.gamecp.base.network.response.RequestError;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;

/* loaded from: classes35.dex */
public class ResponseTypeAdapter extends AbsJsonDeserializer<C19759412Cn> {
    public ResponseTypeAdapter(Gson gson) {
        super(gson);
    }

    @Override // com.google.gson.JsonDeserializer
    public final Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        C19759312Cm c19759312Cm = (C19759312Cm) GsonProtectorUtils.fromJson(this.LIZ, jsonElement, type);
        if (c19759312Cm.LIZ != 0) {
            c19759312Cm.LJ = (RequestError) GsonProtectorUtils.fromJson(this.LIZ, jsonElement.getAsJsonObject().get("data"), RequestError.class);
        }
        return c19759312Cm;
    }
}
