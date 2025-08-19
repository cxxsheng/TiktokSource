package com.bytedance.android.ec.model.response;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ECUIConfig implements Serializable {

    @SerializedName("corner_radius")
    public final boolean cornerRadius;

    @SerializedName("text_bg_color")
    public final String textBgColor;

    @SerializedName("text_color")
    public final String textColor;

    @SerializedName("text_size")
    public final int textSize;

    @SerializedName("text_splitor_color")
    public final String textSplitorColor;

    @SerializedName("text_splitor_style")
    public final int textSplitorStyle;

    public final boolean getCornerRadius() {
        return this.cornerRadius;
    }

    public final String getTextBgColor() {
        return this.textBgColor;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final int getTextSize() {
        return this.textSize;
    }

    public final String getTextSplitorColor() {
        return this.textSplitorColor;
    }

    public final int getTextSplitorStyle() {
        return this.textSplitorStyle;
    }
}
