package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public final class ChannelLinkSingleUserLinkmicConfig {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("toast")
    public String LIZIZ = "邀请好友加入后，再来开启语音聊天";

    public final boolean getEnable() {
        return this.LIZ;
    }

    public final String getToast() {
        return this.LIZIZ;
    }
}
