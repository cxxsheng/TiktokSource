package com.bytedance.android.ec.model.sku;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuClientParams implements Serializable {

    @SerializedName("create_new_activity")
    public final Boolean createNewActivity;

    @SerializedName("default_count")
    public final long defaultCount;

    @SerializedName("default_sku_id")
    public final String defaultSkuId;

    @SerializedName("default_spec_id")
    public final List<String> defaultSpecId;

    @SerializedName("detail_url")
    public final String detailUrl;

    @SerializedName("force_yata_sku")
    public final Integer forceYataSku;

    @SerializedName("hot_sale_type")
    public final Integer hotSaleType;

    @SerializedName("mask_alpha")
    public final Float maskAlpha;

    @SerializedName("mask_background_color")
    public final String maskBackgroundColor;

    @SerializedName("scroll_to_installment")
    public final Boolean scrollToInstallment;

    @SerializedName("sku_session_id")
    public final String skuSessionId;

    @SerializedName("add_cart_toast_type")
    public final Integer standardAddCartToastType;

    public final SkuClientParams copy(List<String> list, String str, long j, Integer num, String str2, Boolean bool, String str3, Integer num2, Boolean bool2, String str4, Float f, Integer num3) {
        return new SkuClientParams(list, str, j, num, str2, bool, str3, num2, bool2, str4, f, num3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuClientParams)) {
            return false;
        }
        SkuClientParams skuClientParams = (SkuClientParams) obj;
        return Intrinsics.areEqual(this.defaultSpecId, skuClientParams.defaultSpecId) && Intrinsics.areEqual(this.defaultSkuId, skuClientParams.defaultSkuId) && this.defaultCount == skuClientParams.defaultCount && Intrinsics.areEqual(this.hotSaleType, skuClientParams.hotSaleType) && Intrinsics.areEqual(this.detailUrl, skuClientParams.detailUrl) && Intrinsics.areEqual(this.scrollToInstallment, skuClientParams.scrollToInstallment) && Intrinsics.areEqual(this.skuSessionId, skuClientParams.skuSessionId) && Intrinsics.areEqual(this.forceYataSku, skuClientParams.forceYataSku) && Intrinsics.areEqual(this.createNewActivity, skuClientParams.createNewActivity) && Intrinsics.areEqual(this.maskBackgroundColor, skuClientParams.maskBackgroundColor) && Intrinsics.areEqual((Object) this.maskAlpha, (Object) skuClientParams.maskAlpha) && Intrinsics.areEqual(this.standardAddCartToastType, skuClientParams.standardAddCartToastType);
    }

    public int hashCode() {
        List<String> list = this.defaultSpecId;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.defaultSkuId;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j = this.defaultCount;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Integer num = this.hotSaleType;
        int iHashCode3 = (i + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.detailUrl;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.scrollToInstallment;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.skuSessionId;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.forceYataSku;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool2 = this.createNewActivity;
        int iHashCode8 = (iHashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str4 = this.maskBackgroundColor;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Float f = this.maskAlpha;
        int iHashCode10 = (iHashCode9 + (f == null ? 0 : f.hashCode())) * 31;
        Integer num3 = this.standardAddCartToastType;
        return iHashCode10 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        return "SkuClientParams(defaultSpecId=" + this.defaultSpecId + ", defaultSkuId=" + this.defaultSkuId + ", defaultCount=" + this.defaultCount + ", hotSaleType=" + this.hotSaleType + ", detailUrl=" + this.detailUrl + ", scrollToInstallment=" + this.scrollToInstallment + ", skuSessionId=" + this.skuSessionId + ", forceYataSku=" + this.forceYataSku + ", createNewActivity=" + this.createNewActivity + ", maskBackgroundColor=" + this.maskBackgroundColor + ", maskAlpha=" + this.maskAlpha + ", standardAddCartToastType=" + this.standardAddCartToastType + ')';
    }

    public final Boolean getCreateNewActivity() {
        return this.createNewActivity;
    }

    public final long getDefaultCount() {
        return this.defaultCount;
    }

    public final String getDefaultSkuId() {
        return this.defaultSkuId;
    }

    public final List<String> getDefaultSpecId() {
        return this.defaultSpecId;
    }

    public final String getDetailUrl() {
        return this.detailUrl;
    }

    public final Integer getForceYataSku() {
        return this.forceYataSku;
    }

    public final Integer getHotSaleType() {
        return this.hotSaleType;
    }

    public final Float getMaskAlpha() {
        return this.maskAlpha;
    }

    public final String getMaskBackgroundColor() {
        return this.maskBackgroundColor;
    }

    public final Boolean getScrollToInstallment() {
        return this.scrollToInstallment;
    }

    public final String getSkuSessionId() {
        return this.skuSessionId;
    }

    public final Integer getStandardAddCartToastType() {
        return this.standardAddCartToastType;
    }

    public SkuClientParams() {
        this(null, null, 1L, null, null, Boolean.FALSE, null, null, Boolean.FALSE, null, null, null);
    }

    public SkuClientParams(List<String> list, String str, long j, Integer num, String str2, Boolean bool, String str3, Integer num2, Boolean bool2, String str4, Float f, Integer num3) {
        this.defaultSpecId = list;
        this.defaultSkuId = str;
        this.defaultCount = j;
        this.hotSaleType = num;
        this.detailUrl = str2;
        this.scrollToInstallment = bool;
        this.skuSessionId = str3;
        this.forceYataSku = num2;
        this.createNewActivity = bool2;
        this.maskBackgroundColor = str4;
        this.maskAlpha = f;
        this.standardAddCartToastType = num3;
    }
}
