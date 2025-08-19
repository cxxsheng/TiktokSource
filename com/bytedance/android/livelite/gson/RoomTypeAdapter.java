package com.bytedance.android.livelite.gson;

import X.C1145510fo2;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;

/* loaded from: classes19.dex */
public class RoomTypeAdapter implements JsonDeserializer<Room> {
    @Override // com.google.gson.JsonDeserializer
    public final Room deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        Room room = (Room) GsonProtectorUtils.fromJson(C1145510fo2.LIZ, jsonElement, type);
        room.init();
        return room;
    }
}
