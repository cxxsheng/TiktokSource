package com.bytedance.android.live.base.model.user;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public class ProfileTextFormat {
    public static int FONT_STYLE_BOLD = 1;
    public static int FONT_STYLE_NORMAL = 0;
    public static int FONT_TYPE_CLARITY_MONO_BOLD = 2;
    public static int FONT_TYPE_COMPATIBLE_NORMAL = 3;
    public static int FONT_TYPE_DEFAULT = 0;
    public static int FONT_TYPE_NORMAL = 1;

    @SerializedName("font_color")
    public String fontColor;

    @SerializedName("font_size")
    public int fontSize;

    @SerializedName("font_style")
    public int fontStyle;

    @SerializedName("font_type")
    public int fontType;

    public String getFontColor() {
        return this.fontColor;
    }

    public int getFontSize() {
        return this.fontSize;
    }

    public int getFontStyle() {
        return this.fontStyle;
    }

    public int getFontType() {
        return this.fontType;
    }

    public void setFontColor(String str) {
        this.fontColor = str;
    }

    public void setFontSize(int i) {
        this.fontSize = i;
    }

    public void setFontStyle(int i) {
        this.fontStyle = i;
    }

    public void setFontType(int i) {
        this.fontType = i;
    }
}
