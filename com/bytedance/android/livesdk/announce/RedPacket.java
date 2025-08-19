package com.bytedance.android.livesdk.announce;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.appointment.RedPacket")
/* loaded from: classes51.dex */
public class RedPacket {

    @SerializedName("amount")
    public Long amount;

    @SerializedName("currency")
    public String currency;

    @SerializedName("orderNo")
    public String orderNo;

    @SerializedName("prompt")
    public String prompt;
}
