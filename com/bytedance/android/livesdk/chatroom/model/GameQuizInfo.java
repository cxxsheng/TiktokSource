package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.GamblingStatusChangedMessage.GameQuizInfo")
/* loaded from: classes34.dex */
public class GameQuizInfo {

    @SerializedName("id")
    public long LIZ;

    @SerializedName("room_id")
    public long LIZIZ;

    @SerializedName("status")
    public int LIZJ;

    public long getRoomId() {
        return this.LIZIZ;
    }

    public int getStatus() {
        return this.LIZJ;
    }
}
