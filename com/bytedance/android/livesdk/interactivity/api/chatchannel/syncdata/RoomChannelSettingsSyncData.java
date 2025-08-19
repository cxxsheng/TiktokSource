package com.bytedance.android.livesdk.interactivity.api.chatchannel.syncdata;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.RoomChannelSettingsSyncData")
/* loaded from: classes27.dex */
public class RoomChannelSettingsSyncData {

    @SerializedName("link_mic_switch")
    public boolean linkMicSwitch;

    @SerializedName("member_invite_switch")
    public boolean memberInviteSwitch;
}
