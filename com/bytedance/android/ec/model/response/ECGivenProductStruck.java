package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECGivenProductStruck implements Serializable {

    @SerializedName("background")
    public final String background;

    @SerializedName("event_params")
    public final Map<String, String> eventParams;

    @SerializedName("jump_url")
    public final String jumpUrl;

    @SerializedName("left_icon")
    public final String leftIcon;

    @SerializedName("products")
    public final List<ECGivenProduct> products;

    @SerializedName("right_icon")
    public final String rightIcon;

    @SerializedName("right_text")
    public final List<ECSpannableText> rightText;

    public final ECGivenProductStruck copy(String str, String str2, String str3, String str4, List<ECSpannableText> list, List<ECGivenProduct> list2, Map<String, String> map) {
        return new ECGivenProductStruck(str, str2, str3, str4, list, list2, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECGivenProductStruck)) {
            return false;
        }
        ECGivenProductStruck eCGivenProductStruck = (ECGivenProductStruck) obj;
        return Intrinsics.areEqual(this.background, eCGivenProductStruck.background) && Intrinsics.areEqual(this.jumpUrl, eCGivenProductStruck.jumpUrl) && Intrinsics.areEqual(this.leftIcon, eCGivenProductStruck.leftIcon) && Intrinsics.areEqual(this.rightIcon, eCGivenProductStruck.rightIcon) && Intrinsics.areEqual(this.rightText, eCGivenProductStruck.rightText) && Intrinsics.areEqual(this.products, eCGivenProductStruck.products) && Intrinsics.areEqual(this.eventParams, eCGivenProductStruck.eventParams);
    }

    public int hashCode() {
        String str = this.background;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.jumpUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.leftIcon;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.rightIcon;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<ECSpannableText> list = this.rightText;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<ECGivenProduct> list2 = this.products;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Map<String, String> map = this.eventParams;
        return iHashCode6 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECGivenProductStruck(background=");
        sb.append(this.background);
        sb.append(", jumpUrl=");
        sb.append(this.jumpUrl);
        sb.append(", leftIcon=");
        sb.append(this.leftIcon);
        sb.append(", rightIcon=");
        sb.append(this.rightIcon);
        sb.append(", rightText=");
        sb.append(this.rightText);
        sb.append(", products=");
        sb.append(this.products);
        sb.append(", eventParams=");
        sb.append(this.eventParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBackground() {
        return this.background;
    }

    public final Map<String, String> getEventParams() {
        return this.eventParams;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final String getLeftIcon() {
        return this.leftIcon;
    }

    public final List<ECGivenProduct> getProducts() {
        return this.products;
    }

    public final String getRightIcon() {
        return this.rightIcon;
    }

    public final List<ECSpannableText> getRightText() {
        return this.rightText;
    }

    public ECGivenProductStruck() {
        this(null, null, null, null, null, null, null);
    }

    public ECGivenProductStruck(String str, String str2, String str3, String str4, List<ECSpannableText> list, List<ECGivenProduct> list2, Map<String, String> map) {
        this.background = str;
        this.jumpUrl = str2;
        this.leftIcon = str3;
        this.rightIcon = str4;
        this.rightText = list;
        this.products = list2;
        this.eventParams = map;
    }
}
