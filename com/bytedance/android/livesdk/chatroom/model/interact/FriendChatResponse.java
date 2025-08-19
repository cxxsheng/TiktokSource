package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.api.room.FriendChatResponse.ResponseData")
/* loaded from: classes51.dex */
public class FriendChatResponse {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("display_text")
    public Text displayText;

    @SerializedName("id")
    public long id;

    @SerializedName("msg_id")
    public long msgId;

    @SerializedName("user")
    public User user;

    public String getContent() {
        return this.content;
    }

    public Text getDisplayText() {
        return this.displayText;
    }

    public long getId() {
        return this.id;
    }

    public long getMsgId() {
        return this.msgId;
    }

    public User getUser() {
        return this.user;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setDisplayText(Text text) {
        this.displayText = text;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setMsgId(long j) {
        this.msgId = j;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
