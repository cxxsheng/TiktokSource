package com.bytedance.android.live.network.gson;

import X.C1430760nE7;
import X.C941030aUE;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;

/* loaded from: classes25.dex */
public class ResponseTypeAdapter extends AbsJsonDeserializer<C941030aUE> {
    public ResponseTypeAdapter(Gson gson) {
        super(gson);
    }

    @Override // com.google.gson.JsonDeserializer
    public final Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        C1430760nE7 c1430760nE7 = (C1430760nE7) GsonProtectorUtils.fromJson(this.LIZ, jsonElement, type);
        if (c1430760nE7.statusCode != 0) {
            c1430760nE7.error = (RequestError) GsonProtectorUtils.fromJson(this.LIZ, jsonElement.getAsJsonObject().get("data"), RequestError.class);
        }
        return c1430760nE7;
    }
}
