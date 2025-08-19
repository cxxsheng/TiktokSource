package com.bytedance.android.ec.model.response.anchorv3;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class MarketingTipComponent implements Serializable {

    @SerializedName("countdown")
    public CountDown countDown;

    @SerializedName("text")
    public String text;

    @SerializedName("type")
    public Integer type = 0;

    public final CountDown getCountDown() {
        return this.countDown;
    }

    public final String getText() {
        return this.text;
    }

    public final Integer getType() {
        return this.type;
    }

    public final void setCountDown(CountDown countDown) {
        this.countDown = countDown;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setType(Integer num) {
        this.type = num;
    }
}
