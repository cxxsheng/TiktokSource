package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class UpdatedSkuPanelInfo {
    public final Long campaignEndTime;
    public final Long campaignStartTime;
    public Long discountPrice;
    public final boolean isInSecKill;
    public final Long maxPrice;
    public final Long minPrice;
    public final Map<String, UpdatedSkuItemInfo> skus;
    public final Long unUseMinPrice;
    public final boolean updateSku;

    public final UpdatedSkuPanelInfo copy(boolean z, Long l, Long l2, boolean z2, Map<String, UpdatedSkuItemInfo> map, Long l3, Long l4, Long l5, Long l6) {
        return new UpdatedSkuPanelInfo(z, l, l2, z2, map, l3, l4, l5, l6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpdatedSkuPanelInfo)) {
            return false;
        }
        UpdatedSkuPanelInfo updatedSkuPanelInfo = (UpdatedSkuPanelInfo) obj;
        return this.isInSecKill == updatedSkuPanelInfo.isInSecKill && Intrinsics.areEqual(this.campaignStartTime, updatedSkuPanelInfo.campaignStartTime) && Intrinsics.areEqual(this.campaignEndTime, updatedSkuPanelInfo.campaignEndTime) && this.updateSku == updatedSkuPanelInfo.updateSku && Intrinsics.areEqual(this.skus, updatedSkuPanelInfo.skus) && Intrinsics.areEqual(this.minPrice, updatedSkuPanelInfo.minPrice) && Intrinsics.areEqual(this.maxPrice, updatedSkuPanelInfo.maxPrice) && Intrinsics.areEqual(this.unUseMinPrice, updatedSkuPanelInfo.unUseMinPrice) && Intrinsics.areEqual(this.discountPrice, updatedSkuPanelInfo.discountPrice);
    }

    public int hashCode() {
        int i = (this.isInSecKill ? 1231 : 1237) * 31;
        Long l = this.campaignStartTime;
        int iHashCode = (i + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.campaignEndTime;
        int iHashCode2 = (((iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31) + (this.updateSku ? 1231 : 1237)) * 31;
        Map<String, UpdatedSkuItemInfo> map = this.skus;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Long l3 = this.minPrice;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.maxPrice;
        int iHashCode5 = (iHashCode4 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.unUseMinPrice;
        int iHashCode6 = (iHashCode5 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.discountPrice;
        return iHashCode6 + (l6 != null ? l6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdatedSkuPanelInfo(isInSecKill=");
        sb.append(this.isInSecKill);
        sb.append(", campaignStartTime=");
        sb.append(this.campaignStartTime);
        sb.append(", campaignEndTime=");
        sb.append(this.campaignEndTime);
        sb.append(", updateSku=");
        sb.append(this.updateSku);
        sb.append(", skus=");
        sb.append(this.skus);
        sb.append(", minPrice=");
        sb.append(this.minPrice);
        sb.append(", maxPrice=");
        sb.append(this.maxPrice);
        sb.append(", unUseMinPrice=");
        sb.append(this.unUseMinPrice);
        sb.append(", discountPrice=");
        sb.append(this.discountPrice);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getCampaignEndTime() {
        return this.campaignEndTime;
    }

    public final Long getCampaignStartTime() {
        return this.campaignStartTime;
    }

    public final Long getDiscountPrice() {
        return this.discountPrice;
    }

    public final Long getMaxPrice() {
        return this.maxPrice;
    }

    public final Long getMinPrice() {
        return this.minPrice;
    }

    public final Map<String, UpdatedSkuItemInfo> getSkus() {
        return this.skus;
    }

    public final Long getUnUseMinPrice() {
        return this.unUseMinPrice;
    }

    public final boolean getUpdateSku() {
        return this.updateSku;
    }

    public final boolean isInSecKill() {
        return this.isInSecKill;
    }

    public final void setDiscountPrice(Long l) {
        this.discountPrice = l;
    }

    public UpdatedSkuPanelInfo(boolean z, Long l, Long l2, boolean z2, Map<String, UpdatedSkuItemInfo> map, Long l3, Long l4, Long l5, Long l6) {
        this.isInSecKill = z;
        this.campaignStartTime = l;
        this.campaignEndTime = l2;
        this.updateSku = z2;
        this.skus = map;
        this.minPrice = l3;
        this.maxPrice = l4;
        this.unUseMinPrice = l5;
        this.discountPrice = l6;
    }
}
