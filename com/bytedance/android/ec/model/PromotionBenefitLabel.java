package com.bytedance.android.ec.model;

import X.C0NC9;
import X.C623080OPf;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class PromotionBenefitLabel implements Serializable {
    public static final C0NC9 Companion = new Object() { // from class: X.0NC9
    };
    public transient boolean a;
    public ColorPattern colorPattern;

    @SerializedName("color_style")
    public final int colorStyle;
    public DivLinePattern divLinePattern;

    @SerializedName("div_line")
    public final int divLineStyle;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, String> extra;

    @SerializedName("left")
    public final C623080OPf left;

    @SerializedName("left_text")
    public final String leftText;

    @SerializedName("right")
    public final List<C623080OPf> right;

    @SerializedName("right_icon")
    public final ECUrlModel rightIcon;

    @SerializedName("right_text")
    public final String rightText;

    @SerializedName("tag_track")
    public final RitTagTrack tagTrack;
    public TextPattern textPattern;

    @SerializedName("text_style")
    public int textStyle;

    public final ColorPattern getColorPattern() {
        return this.colorPattern;
    }

    public final int getColorStyle() {
        return this.colorStyle;
    }

    public final DivLinePattern getDivLinePattern() {
        return this.divLinePattern;
    }

    public final int getDivLineStyle() {
        return this.divLineStyle;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final C623080OPf getLeft() {
        return this.left;
    }

    public final String getLeftText() {
        return this.leftText;
    }

    public final List<C623080OPf> getRight() {
        return this.right;
    }

    public final ECUrlModel getRightIcon() {
        return this.rightIcon;
    }

    public final String getRightText() {
        return this.rightText;
    }

    public final RitTagTrack getTagTrack() {
        return this.tagTrack;
    }

    public final TextPattern getTextPattern() {
        return this.textPattern;
    }

    public final int getTextStyle() {
        return this.textStyle;
    }

    public final boolean isUsable() {
        return this.a;
    }

    public PromotionBenefitLabel() {
        this(null, null, "", "", null, 0, 0, 0, null, null);
    }

    public final PromotionBenefitLabel createClone() {
        return new PromotionBenefitLabel(this.left, this.right, this.leftText, this.rightText, this.rightIcon, this.textStyle, this.colorStyle, this.divLineStyle, this.extra, null);
    }

    public final void setColorPattern(ColorPattern colorPattern) {
        this.colorPattern = colorPattern;
    }

    public final void setDivLinePattern(DivLinePattern divLinePattern) {
        this.divLinePattern = divLinePattern;
    }

    public final void setTextPattern(TextPattern textPattern) {
        this.textPattern = textPattern;
    }

    public final void setTextStyle(int i) {
        this.textStyle = i;
    }

    public final void setUsable(boolean z) {
        this.a = z;
    }

    public PromotionBenefitLabel(C623080OPf c623080OPf, List<C623080OPf> list, String str, String str2, ECUrlModel eCUrlModel, int i, int i2, int i3, Map<String, String> map, RitTagTrack ritTagTrack) {
        this.left = c623080OPf;
        this.right = list;
        this.leftText = str;
        this.rightText = str2;
        this.rightIcon = eCUrlModel;
        this.textStyle = i;
        this.colorStyle = i2;
        this.divLineStyle = i3;
        this.extra = map;
        this.tagTrack = ritTagTrack;
        this.a = true;
    }
}
