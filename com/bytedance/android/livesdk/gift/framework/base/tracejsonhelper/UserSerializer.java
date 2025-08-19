package com.bytedance.android.livesdk.gift.framework.base.tracejsonhelper;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;

/* loaded from: classes39.dex */
public final class UserSerializer implements JsonSerializer<IBaseUser> {
    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(IBaseUser iBaseUser, Type type, JsonSerializationContext jsonSerializationContext) {
        String idString;
        String nickName;
        String idString2;
        String webcastId;
        IBaseUser iBaseUser2 = iBaseUser;
        JsonObject jsonObject = new JsonObject();
        if (iBaseUser2 == null || (idString = iBaseUser2.getIdString()) == null) {
            idString = "0";
        }
        jsonObject.addProperty("id", idString);
        String str = "";
        if (iBaseUser2 == null || (nickName = iBaseUser2.getNickName()) == null) {
            nickName = "";
        }
        jsonObject.addProperty("nickname", nickName);
        if (iBaseUser2 == null || (idString2 = iBaseUser2.getIdString()) == null) {
            idString2 = "";
        }
        jsonObject.addProperty("id_str", idString2);
        if (iBaseUser2 != null && (webcastId = iBaseUser2.getWebcastId()) != null) {
            str = webcastId;
        }
        jsonObject.addProperty("webcast_uid", str);
        return jsonObject;
    }
}
