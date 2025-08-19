package com.bytedance.android.livesdk.chatroom.interact.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes51.dex */
public class BaseSearchBar {

    @SerializedName("bg_image")
    public ImageModel backgroundImage;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content = "";
}
