package com.bytedance.android.gamecp.host_api.im;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes51.dex */
public final class InteractionPlayBanMessage implements IMMessage {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title = "";

    @SerializedName("text")
    public final String text = "";

    @SerializedName("detail_url")
    public final String detailUrl = "";
}
