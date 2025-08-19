package com.bytedance.android.livesdk.gift.framework.base.tracejsonhelper;

import X.C1651860syj;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;

/* loaded from: classes27.dex */
public final class DialogIconModelSerializer implements JsonSerializer<C1651860syj> {
    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(C1651860syj c1651860syj, Type type, JsonSerializationContext jsonSerializationContext) {
        Object objValueOf;
        boolean z;
        Object obj;
        IGift iGift;
        C1651860syj c1651860syj2 = c1651860syj;
        JsonObject jsonObject = new JsonObject();
        Object obj2 = "";
        if (c1651860syj2 == null || (iGift = c1651860syj2.LIZ) == null) {
            objValueOf = "";
        } else {
            objValueOf = Long.valueOf(iGift.getId());
        }
        jsonObject.addProperty("gift", String.valueOf(objValueOf));
        if (c1651860syj2 != null) {
            z = c1651860syj2.LJ;
        } else {
            z = false;
        }
        jsonObject.addProperty("isProp", String.valueOf(z));
        if (c1651860syj2 != null && (obj = c1651860syj2.LJI) != null) {
            obj2 = obj;
        }
        jsonObject.addProperty("propInfo", String.valueOf(obj2));
        return jsonObject;
    }
}
