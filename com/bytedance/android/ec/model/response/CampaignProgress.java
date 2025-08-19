package com.bytedance.android.ec.model.response;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class CampaignProgress implements Serializable {

    @SerializedName("count_down")
    public final CountDown countDown;

    @SerializedName("left_text")
    public final String leftText;

    @SerializedName("right_text")
    public final String rightText;

    public final CountDown getCountDown() {
        return this.countDown;
    }

    public final String getLeftText() {
        return this.leftText;
    }

    public final String getRightText() {
        return this.rightText;
    }
}
