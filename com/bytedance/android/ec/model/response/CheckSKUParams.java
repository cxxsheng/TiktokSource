package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CheckSKUParams implements Serializable {

    @SerializedName("add_cart_opt_live")
    public final Integer addCartOptLive;

    @SerializedName("biz_identifier")
    public final String bizIdentifier;

    @SerializedName("button_type")
    public final int buttonType;

    @SerializedName("force_yata_sku")
    public final int forceYataSku;

    @SerializedName("height_percent")
    public final Integer heightPercent;

    @SerializedName("live_shop_mode")
    public final Long liveShopMode;

    @SerializedName("mask_alpha")
    public final Float maskAlpha;

    @SerializedName("origin_id")
    public final String originId;

    @SerializedName("origin_type")
    public final String originType;

    @SerializedName("warehouse_list_id")
    public final Long warehouseListId;

    public final CheckSKUParams copy(int i, String str, String str2, String str3, int i2, Integer num, Integer num2, Float f, Long l, Long l2) {
        return new CheckSKUParams(i, str, str2, str3, i2, num, num2, f, l, l2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CheckSKUParams)) {
            return false;
        }
        CheckSKUParams checkSKUParams = (CheckSKUParams) obj;
        return this.forceYataSku == checkSKUParams.forceYataSku && Intrinsics.areEqual(this.bizIdentifier, checkSKUParams.bizIdentifier) && Intrinsics.areEqual(this.originId, checkSKUParams.originId) && Intrinsics.areEqual(this.originType, checkSKUParams.originType) && this.buttonType == checkSKUParams.buttonType && Intrinsics.areEqual(this.addCartOptLive, checkSKUParams.addCartOptLive) && Intrinsics.areEqual(this.heightPercent, checkSKUParams.heightPercent) && Intrinsics.areEqual((Object) this.maskAlpha, (Object) checkSKUParams.maskAlpha) && Intrinsics.areEqual(this.warehouseListId, checkSKUParams.warehouseListId) && Intrinsics.areEqual(this.liveShopMode, checkSKUParams.liveShopMode);
    }

    public int hashCode() {
        int i = this.forceYataSku * 31;
        String str = this.bizIdentifier;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.originId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.originType;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.buttonType) * 31;
        Integer num = this.addCartOptLive;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.heightPercent;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Float f = this.maskAlpha;
        int iHashCode6 = (iHashCode5 + (f == null ? 0 : f.hashCode())) * 31;
        Long l = this.warehouseListId;
        int iHashCode7 = (iHashCode6 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.liveShopMode;
        return iHashCode7 + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckSKUParams(forceYataSku=");
        sb.append(this.forceYataSku);
        sb.append(", bizIdentifier=");
        sb.append(this.bizIdentifier);
        sb.append(", originId=");
        sb.append(this.originId);
        sb.append(", originType=");
        sb.append(this.originType);
        sb.append(", buttonType=");
        sb.append(this.buttonType);
        sb.append(", addCartOptLive=");
        sb.append(this.addCartOptLive);
        sb.append(", heightPercent=");
        sb.append(this.heightPercent);
        sb.append(", maskAlpha=");
        sb.append(this.maskAlpha);
        sb.append(", warehouseListId=");
        sb.append(this.warehouseListId);
        sb.append(", liveShopMode=");
        sb.append(this.liveShopMode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getAddCartOptLive() {
        return this.addCartOptLive;
    }

    public final String getBizIdentifier() {
        return this.bizIdentifier;
    }

    public final int getButtonType() {
        return this.buttonType;
    }

    public final int getForceYataSku() {
        return this.forceYataSku;
    }

    public final Integer getHeightPercent() {
        return this.heightPercent;
    }

    public final Long getLiveShopMode() {
        return this.liveShopMode;
    }

    public final Float getMaskAlpha() {
        return this.maskAlpha;
    }

    public final String getOriginId() {
        return this.originId;
    }

    public final String getOriginType() {
        return this.originType;
    }

    public final Long getWarehouseListId() {
        return this.warehouseListId;
    }

    public CheckSKUParams() {
        this(0, null, null, null, 0, null, null, null, null, null);
    }

    public CheckSKUParams(int i, String str, String str2, String str3, int i2, Integer num, Integer num2, Float f, Long l, Long l2) {
        this.forceYataSku = i;
        this.bizIdentifier = str;
        this.originId = str2;
        this.originType = str3;
        this.buttonType = i2;
        this.addCartOptLive = num;
        this.heightPercent = num2;
        this.maskAlpha = f;
        this.warehouseListId = l;
        this.liveShopMode = l2;
    }
}
