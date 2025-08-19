package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECCombination implements Serializable {

    @SerializedName("id")
    public final String combinationId;

    @SerializedName("max_price")
    public final Long combinationMaxPrice;

    @SerializedName("min_price")
    public final long combinationMinPrice;

    @SerializedName("products")
    public final List<ECCombinationProduct> combinationProducts;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String combinationTitle;

    @SerializedName("jump_url")
    public final String jumpUrl;

    @SerializedName("origin_max_price")
    public final Long originMaxPrice;

    @SerializedName("origin_min_price")
    public final long originMinPrice;

    @SerializedName("poi")
    public final String poi;

    @SerializedName("pop_style")
    public final PopStyle popStyle;

    public final ECCombination copy(String str, String str2, List<ECCombinationProduct> list, long j, Long l, long j2, Long l2, String str3, String str4, PopStyle popStyle) {
        return new ECCombination(str, str2, list, j, l, j2, l2, str3, str4, popStyle);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECCombination)) {
            return false;
        }
        ECCombination eCCombination = (ECCombination) obj;
        return Intrinsics.areEqual(this.combinationId, eCCombination.combinationId) && Intrinsics.areEqual(this.combinationTitle, eCCombination.combinationTitle) && Intrinsics.areEqual(this.combinationProducts, eCCombination.combinationProducts) && this.originMinPrice == eCCombination.originMinPrice && Intrinsics.areEqual(this.originMaxPrice, eCCombination.originMaxPrice) && this.combinationMinPrice == eCCombination.combinationMinPrice && Intrinsics.areEqual(this.combinationMaxPrice, eCCombination.combinationMaxPrice) && Intrinsics.areEqual(this.jumpUrl, eCCombination.jumpUrl) && Intrinsics.areEqual(this.poi, eCCombination.poi) && Intrinsics.areEqual(this.popStyle, eCCombination.popStyle);
    }

    public int hashCode() {
        String str = this.combinationId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.combinationTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<ECCombinationProduct> list = this.combinationProducts;
        int iHashCode3 = list == null ? 0 : list.hashCode();
        long j = this.originMinPrice;
        int i = (((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Long l = this.originMaxPrice;
        int iHashCode4 = l == null ? 0 : l.hashCode();
        long j2 = this.combinationMinPrice;
        int i2 = (((i + iHashCode4) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        Long l2 = this.combinationMaxPrice;
        int iHashCode5 = (i2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str3 = this.jumpUrl;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.poi;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        PopStyle popStyle = this.popStyle;
        return iHashCode7 + (popStyle != null ? popStyle.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECCombination(combinationId=");
        sb.append(this.combinationId);
        sb.append(", combinationTitle=");
        sb.append(this.combinationTitle);
        sb.append(", combinationProducts=");
        sb.append(this.combinationProducts);
        sb.append(", originMinPrice=");
        sb.append(this.originMinPrice);
        sb.append(", originMaxPrice=");
        sb.append(this.originMaxPrice);
        sb.append(", combinationMinPrice=");
        sb.append(this.combinationMinPrice);
        sb.append(", combinationMaxPrice=");
        sb.append(this.combinationMaxPrice);
        sb.append(", jumpUrl=");
        sb.append(this.jumpUrl);
        sb.append(", poi=");
        sb.append(this.poi);
        sb.append(", popStyle=");
        sb.append(this.popStyle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCombinationId() {
        return this.combinationId;
    }

    public final Long getCombinationMaxPrice() {
        return this.combinationMaxPrice;
    }

    public final long getCombinationMinPrice() {
        return this.combinationMinPrice;
    }

    public final List<ECCombinationProduct> getCombinationProducts() {
        return this.combinationProducts;
    }

    public final String getCombinationTitle() {
        return this.combinationTitle;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final Long getOriginMaxPrice() {
        return this.originMaxPrice;
    }

    public final long getOriginMinPrice() {
        return this.originMinPrice;
    }

    public final String getPoi() {
        return this.poi;
    }

    public final PopStyle getPopStyle() {
        return this.popStyle;
    }

    public ECCombination() {
        this(null, null, null, 0L, null, 0L, null, null, null, null);
    }

    public ECCombination(String str, String str2, List<ECCombinationProduct> list, long j, Long l, long j2, Long l2, String str3, String str4, PopStyle popStyle) {
        this.combinationId = str;
        this.combinationTitle = str2;
        this.combinationProducts = list;
        this.originMinPrice = j;
        this.originMaxPrice = l;
        this.combinationMinPrice = j2;
        this.combinationMaxPrice = l2;
        this.jumpUrl = str3;
        this.poi = str4;
        this.popStyle = popStyle;
    }
}
