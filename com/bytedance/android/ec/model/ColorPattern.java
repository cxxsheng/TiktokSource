package com.bytedance.android.ec.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ColorPattern implements Serializable {

    @SerializedName("border_color")
    public final String borderColor;

    @SerializedName("left_bg_color")
    public final String leftBgColor;

    @SerializedName("left_text_color")
    public final String leftTextColor;

    @SerializedName("right_bg_color")
    public final String rightBgColor;

    @SerializedName("right_text_color")
    public final String rightTextColor;

    public final ColorPattern copy(String str, String str2, String str3, String str4, String str5) {
        return new ColorPattern(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ColorPattern)) {
            return false;
        }
        ColorPattern colorPattern = (ColorPattern) obj;
        return Intrinsics.areEqual(this.leftTextColor, colorPattern.leftTextColor) && Intrinsics.areEqual(this.rightTextColor, colorPattern.rightTextColor) && Intrinsics.areEqual(this.leftBgColor, colorPattern.leftBgColor) && Intrinsics.areEqual(this.rightBgColor, colorPattern.rightBgColor) && Intrinsics.areEqual(this.borderColor, colorPattern.borderColor);
    }

    public int hashCode() {
        String str = this.leftTextColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.rightTextColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.leftBgColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.rightBgColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.borderColor;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ColorPattern(leftTextColor=");
        sb.append(this.leftTextColor);
        sb.append(", rightTextColor=");
        sb.append(this.rightTextColor);
        sb.append(", leftBgColor=");
        sb.append(this.leftBgColor);
        sb.append(", rightBgColor=");
        sb.append(this.rightBgColor);
        sb.append(", borderColor=");
        sb.append(this.borderColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBorderColor() {
        return this.borderColor;
    }

    public final String getLeftBgColor() {
        return this.leftBgColor;
    }

    public final String getLeftTextColor() {
        return this.leftTextColor;
    }

    public final String getRightBgColor() {
        return this.rightBgColor;
    }

    public final String getRightTextColor() {
        return this.rightTextColor;
    }

    public ColorPattern() {
        this(null, null, null, null, null);
    }

    public ColorPattern(String str, String str2, String str3, String str4, String str5) {
        this.leftTextColor = str;
        this.rightTextColor = str2;
        this.leftBgColor = str3;
        this.rightBgColor = str4;
        this.borderColor = str5;
    }
}
