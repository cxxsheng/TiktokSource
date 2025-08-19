package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.GiftCycleReleaseMessage.GiftIcon")
/* loaded from: classes34.dex */
public class GiftIcon {

    @SerializedName("gift_id")
    public long LIZ;

    @SerializedName("icon")
    public ImageModel LIZIZ;

    public long getGiftId() {
        return this.LIZ;
    }

    public ImageModel getIcon() {
        return this.LIZIZ;
    }
}
