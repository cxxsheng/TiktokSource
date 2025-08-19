package com.bytedance.android.live.network.gson;

import X.C288400BBz;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Type;

/* loaded from: classes25.dex */
public class ListResponseTypeAdapter extends AbsJsonDeserializer<C288400BBz> {
    public ListResponseTypeAdapter(Gson gson) {
        super(gson);
    }

    @Override // com.google.gson.JsonDeserializer
    public final Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        int asInt = asJsonObject.get("status_code").getAsInt();
        if (asInt == 0) {
            return GsonProtectorUtils.fromJson(this.LIZ, jsonElement, type);
        }
        C288400BBz c288400BBz = new C288400BBz();
        c288400BBz.LIZ = asInt;
        c288400BBz.LIZJ = (R) GsonProtectorUtils.fromJson(this.LIZ, asJsonObject.get(MiPushMessage.KEY_EXTRA), Extra.class);
        c288400BBz.LIZLLL = (RequestError) GsonProtectorUtils.fromJson(this.LIZ, asJsonObject.get("data"), RequestError.class);
        return c288400BBz;
    }
}
