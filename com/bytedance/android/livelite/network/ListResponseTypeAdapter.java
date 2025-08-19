package com.bytedance.android.livelite.network;

import X.C1HD1;
import X.C1HD2;
import com.bytedance.android.livelite.pb.Extra;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Type;

/* loaded from: classes48.dex */
public class ListResponseTypeAdapter extends AbsJsonDeserializer<C1HD2> {
    @Override // com.google.gson.JsonDeserializer
    public final Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        int asInt = asJsonObject.get("status_code").getAsInt();
        if (asInt == 0) {
            return GsonProtectorUtils.fromJson((Gson) null, jsonElement, type);
        }
        C1HD1<T, Extra> c1hd1 = new C1HD1<T, Extra>() { // from class: X.1HD2
        };
        c1hd1.LIZ = asInt;
        c1hd1.LIZJ = (R) GsonProtectorUtils.fromJson((Gson) null, asJsonObject.get(MiPushMessage.KEY_EXTRA), Extra.class);
        GsonProtectorUtils.fromJson((Gson) null, asJsonObject.get("data"), RequestError.class);
        return c1hd1;
    }
}
