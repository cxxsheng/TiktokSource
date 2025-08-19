package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ButtonUIParam implements Serializable {

    @SerializedName("bg_color")
    public final String bgColor;

    @SerializedName("gradient_info")
    public final GradientInfo gradientInfo;

    @SerializedName("sub_text_color")
    public final String subTextColor;

    @SerializedName("text_color")
    public final String textColor;

    public final ButtonUIParam copy(String str, String str2, String str3, GradientInfo gradientInfo) {
        return new ButtonUIParam(str, str2, str3, gradientInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ButtonUIParam)) {
            return false;
        }
        ButtonUIParam buttonUIParam = (ButtonUIParam) obj;
        return Intrinsics.areEqual(this.bgColor, buttonUIParam.bgColor) && Intrinsics.areEqual(this.textColor, buttonUIParam.textColor) && Intrinsics.areEqual(this.subTextColor, buttonUIParam.subTextColor) && Intrinsics.areEqual(this.gradientInfo, buttonUIParam.gradientInfo);
    }

    public int hashCode() {
        String str = this.bgColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.textColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subTextColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        GradientInfo gradientInfo = this.gradientInfo;
        return iHashCode3 + (gradientInfo != null ? gradientInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ButtonUIParam(bgColor=");
        sb.append(this.bgColor);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", subTextColor=");
        sb.append(this.subTextColor);
        sb.append(", gradientInfo=");
        sb.append(this.gradientInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBgColor() {
        return this.bgColor;
    }

    public final GradientInfo getGradientInfo() {
        return this.gradientInfo;
    }

    public final String getSubTextColor() {
        return this.subTextColor;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public ButtonUIParam() {
        this(null, null, null, null);
    }

    public ButtonUIParam(String str, String str2, String str3, GradientInfo gradientInfo) {
        this.bgColor = str;
        this.textColor = str2;
        this.subTextColor = str3;
        this.gradientInfo = gradientInfo;
    }
}
