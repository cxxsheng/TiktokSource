package com.bytedance.android.ec.model.response.anchorv3;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class PromotionProductPrivilegesTextConfigStruct implements Serializable {

    @SerializedName("text")
    public String text;

    @SerializedName("text_bg_color")
    public String textBgColor;

    @SerializedName("text_border_color")
    public String textBorderColor;

    @SerializedName("text_color")
    public String textColor;

    @SerializedName("weight")
    public int weight;

    public final String getText() {
        return this.text;
    }

    public final String getTextBgColor() {
        return this.textBgColor;
    }

    public final String getTextBorderColor() {
        return this.textBorderColor;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final int getWeight() {
        return this.weight;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTextBgColor(String str) {
        this.textBgColor = str;
    }

    public final void setTextBorderColor(String str) {
        this.textBorderColor = str;
    }

    public final void setTextColor(String str) {
        this.textColor = str;
    }

    public final void setWeight(int i) {
        this.weight = i;
    }
}
