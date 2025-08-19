package com.bytedance.android.livesdk.chatroom.model.interact;

import android.text.TextUtils;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes51.dex */
public class UpdateLinkTypeReplyResponse implements IUpdateLinkTypeResponse {

    @IgnoreProtoFieldCheck
    @SerializedName("ack_message")
    public String ackMessage;

    @SerializedName("live_core_ext_info")
    public String liveCoreExtInfo;

    @SerializedName("rtc_ext_info")
    public String rtcExtInfo;

    public String getAckMessage() {
        return this.ackMessage;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IUpdateLinkTypeResponse
    public String getLiveCoreExtInfo() {
        return this.liveCoreExtInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IUpdateLinkTypeResponse
    public String getRtcExtInfo() {
        return this.rtcExtInfo;
    }

    public boolean isValid() {
        if (!TextUtils.isEmpty(this.rtcExtInfo) && !TextUtils.isEmpty(this.liveCoreExtInfo)) {
            return true;
        }
        return false;
    }
}
