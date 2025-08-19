package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.NotifyMessage.Content")
/* loaded from: classes51.dex */
public class NotifyHighlightContent {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("need_high_light")
    public boolean needHighlight;
}
