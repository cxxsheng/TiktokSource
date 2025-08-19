package com.bytedance.android.gamecp.common.network.networklib.gson;

import X.C12J1;
import X.C12J3;
import com.bytedance.android.gamecp.base.network.response.RequestError;
import com.bytedance.android.gamecp.host_api.model.network.Extra;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Type;

/* loaded from: classes35.dex */
public class ListResponseTypeAdapter extends AbsJsonDeserializer<C12J3> {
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
        C12J1<T, Extra> c12j1 = new C12J1<T, Extra>() { // from class: X.12J3
        };
        c12j1.LIZ = asInt;
        c12j1.LIZJ = (R) GsonProtectorUtils.fromJson(this.LIZ, asJsonObject.get(MiPushMessage.KEY_EXTRA), Extra.class);
        c12j1.LIZLLL = (RequestError) GsonProtectorUtils.fromJson(this.LIZ, asJsonObject.get("data"), RequestError.class);
        return c12j1;
    }
}
