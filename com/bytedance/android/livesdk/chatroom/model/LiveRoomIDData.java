package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

@ProtoMessage("webcast.api.room.LiveRoomIDData")
/* loaded from: classes51.dex */
public class LiveRoomIDData {

    @SerializedName("room_id_str")
    public Map<String, String> roomIdStr;

    @SerializedName("room_id")
    public Map<Long, Long> roomIds;

    @SerializedName("open_room_id")
    public Map<String, Long> roomIdsForOpenId;

    public Map<String, Long> getRoomIds() {
        return UserIdCompat.CC.userIdKeys(this.roomIds, this.roomIdsForOpenId);
    }
}
