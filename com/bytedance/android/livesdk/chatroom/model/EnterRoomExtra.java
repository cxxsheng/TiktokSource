package com.bytedance.android.livesdk.chatroom.model;

import X.C1621690sC4;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.room.EnterRoomResponse.EnterRoomExtra")
/* loaded from: classes51.dex */
public class EnterRoomExtra extends Extra {

    @SerializedName("digg_color")
    public int diggColor;

    @IgnoreProtoFieldCheck
    public String errorMsg;

    @SerializedName("is_official_channel")
    public boolean isOfficialChannel;

    @SerializedName("connect_page")
    public ConnectPage mConnectPage;

    @SerializedName("enter_msg")
    public C1621690sC4 memberMessage;

    @IgnoreProtoFieldCheck
    @SerializedName("signature")
    public String rSignature;

    @IgnoreProtoFieldCheck
    @SerializedName("unable_retry")
    public String unableRetry;

    @IgnoreProtoFieldCheck
    @SerializedName("vs_type")
    public String vsType;

    @SerializedName("pay_scores")
    public long payScores = -1;

    @SerializedName("city_name")
    public String cityName = "";

    public boolean isVSType() {
        if (!TextUtils.isEmpty(this.vsType)) {
            if ("live".equals(this.vsType) || "premiere".equals(this.vsType)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
