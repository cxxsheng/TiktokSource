package com.bytedance.android.live.broadcast.xplay;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;

/* loaded from: classes25.dex */
public final class XplayMessageDeserializer implements JsonDeserializer<XplayMessage> {
    @Override // com.google.gson.JsonDeserializer
    public final XplayMessage deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        JsonObject asJsonObject;
        String asString;
        JsonObject asJsonObject2;
        JsonElement jsonElement2;
        String asString2;
        if (jsonElement != null && (asJsonObject = jsonElement.getAsJsonObject()) != null) {
            JsonElement jsonElement3 = asJsonObject.get("action");
            String str = "";
            if (jsonElement3 == null || (asString = jsonElement3.getAsString()) == null) {
                asString = "";
            }
            Class<? extends BaseMessageData> messageType = XplayMessageType.Companion.findType(asString).getMessageType();
            JsonElement jsonElement4 = asJsonObject.get("body");
            JsonObject asJsonObject3 = null;
            if (jsonElement4 != null) {
                asJsonObject2 = jsonElement4.getAsJsonObject();
            } else {
                asJsonObject2 = null;
            }
            Gson gson = GsonHelper.get();
            if (asJsonObject2 != null) {
                asJsonObject3 = asJsonObject2.getAsJsonObject("data");
            }
            BaseMessageData baseMessageData = (BaseMessageData) GsonProtectorUtils.fromJson(gson, (JsonElement) asJsonObject3, (Class) messageType);
            if (asJsonObject2 != null && (jsonElement2 = asJsonObject2.get("type")) != null && (asString2 = jsonElement2.getAsString()) != null) {
                str = asString2;
            }
            return new XplayMessage(asString, 0L, new XplayMessageBody(str, baseMessageData));
        }
        throw new JsonParseException("json object is null");
    }
}
