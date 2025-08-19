package com.bytedance.android.ec.model.response.anchorv3;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class PromotionLampStruct implements Serializable {

    @SerializedName("lamp_message")
    public final String lampMessage;

    @SerializedName("lamp_msg_type")
    public final Integer msgType;

    @SerializedName("user_avatar")
    public final String userAvatar;

    @SerializedName("user_name")
    public final String userName;

    public final String getLampMessage() {
        return this.lampMessage;
    }

    public final Integer getMsgType() {
        return this.msgType;
    }

    public final String getUserAvatar() {
        return this.userAvatar;
    }

    public final String getUserName() {
        return this.userName;
    }
}
