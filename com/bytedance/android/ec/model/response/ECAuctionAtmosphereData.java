package com.bytedance.android.ec.model.response;

import X.C1G9Z;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ECAuctionAtmosphereData implements Serializable {
    public static final C1G9Z Companion = new C1G9Z();

    @SerializedName("bg_color")
    public final String bgColor;

    @SerializedName("bg_colors")
    public final List<String> bgColors;

    @SerializedName("border_color")
    public final String borderColor;

    @SerializedName("border_colors")
    public final List<String> borderColors;

    @SerializedName("img")
    public final String img;

    @SerializedName("left_margin")
    public final long leftMargin;

    @SerializedName("num")
    public final String num;

    @SerializedName("top_img")
    public final String topImg;

    public final ECAuctionAtmosphereData copy(String str, String str2, String str3, String str4, long j, List<String> list, List<String> list2, String str5) {
        return new ECAuctionAtmosphereData(str, str2, str3, str4, j, list, list2, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECAuctionAtmosphereData)) {
            return false;
        }
        ECAuctionAtmosphereData eCAuctionAtmosphereData = (ECAuctionAtmosphereData) obj;
        return Intrinsics.areEqual(this.img, eCAuctionAtmosphereData.img) && Intrinsics.areEqual(this.num, eCAuctionAtmosphereData.num) && Intrinsics.areEqual(this.bgColor, eCAuctionAtmosphereData.bgColor) && Intrinsics.areEqual(this.borderColor, eCAuctionAtmosphereData.borderColor) && this.leftMargin == eCAuctionAtmosphereData.leftMargin && Intrinsics.areEqual(this.bgColors, eCAuctionAtmosphereData.bgColors) && Intrinsics.areEqual(this.borderColors, eCAuctionAtmosphereData.borderColors) && Intrinsics.areEqual(this.topImg, eCAuctionAtmosphereData.topImg);
    }

    public int hashCode() {
        String str = this.img;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.num;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bgColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.borderColor;
        int iHashCode4 = str4 == null ? 0 : str4.hashCode();
        long j = this.leftMargin;
        int i = (((iHashCode3 + iHashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        List<String> list = this.bgColors;
        int iHashCode5 = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.borderColors;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str5 = this.topImg;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECAuctionAtmosphereData(img=");
        sb.append(this.img);
        sb.append(", num=");
        sb.append(this.num);
        sb.append(", bgColor=");
        sb.append(this.bgColor);
        sb.append(", borderColor=");
        sb.append(this.borderColor);
        sb.append(", leftMargin=");
        sb.append(this.leftMargin);
        sb.append(", bgColors=");
        sb.append(this.bgColors);
        sb.append(", borderColors=");
        sb.append(this.borderColors);
        sb.append(", topImg=");
        sb.append(this.topImg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBgColor() {
        return this.bgColor;
    }

    public final List<String> getBgColors() {
        return this.bgColors;
    }

    public final String getBorderColor() {
        return this.borderColor;
    }

    public final List<String> getBorderColors() {
        return this.borderColors;
    }

    public final String getImg() {
        return this.img;
    }

    public final long getLeftMargin() {
        return this.leftMargin;
    }

    public final String getNum() {
        return this.num;
    }

    public final String getTopImg() {
        return this.topImg;
    }

    public ECAuctionAtmosphereData() {
        this(null, null, null, null, 0L, null, null, null);
    }

    public ECAuctionAtmosphereData(String str, String str2, String str3, String str4, long j, List<String> list, List<String> list2, String str5) {
        this.img = str;
        this.num = str2;
        this.bgColor = str3;
        this.borderColor = str4;
        this.leftMargin = j;
        this.bgColors = list;
        this.borderColors = list2;
        this.topImg = str5;
    }
}
