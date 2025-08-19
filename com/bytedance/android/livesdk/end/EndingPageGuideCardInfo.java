package com.bytedance.android.livesdk.end;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class EndingPageGuideCardInfo extends LiveEndOuterParam {

    @SerializedName("card_type")
    public final Long cardType;

    @SerializedName("safe_card_info")
    public final SafeCardInfo safeCardInfo;

    @SerializedName("shop_card_info")
    public final EndingPageShopCardInfo shopCardInfo;

    @SerializedName("subscribe_card_info")
    public final VipLiveEndData vipLiveEndData;

    @SerializedName("ecom_window_rank_data")
    public final EcomWindowRankGuideCardData windowRankData;

    public final EndingPageGuideCardInfo copy(Long l, EcomWindowRankGuideCardData ecomWindowRankGuideCardData, EndingPageShopCardInfo endingPageShopCardInfo, SafeCardInfo safeCardInfo, VipLiveEndData vipLiveEndData) {
        return new EndingPageGuideCardInfo(l, ecomWindowRankGuideCardData, endingPageShopCardInfo, safeCardInfo, vipLiveEndData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EndingPageGuideCardInfo)) {
            return false;
        }
        EndingPageGuideCardInfo endingPageGuideCardInfo = (EndingPageGuideCardInfo) obj;
        return Intrinsics.areEqual(this.cardType, endingPageGuideCardInfo.cardType) && Intrinsics.areEqual(this.windowRankData, endingPageGuideCardInfo.windowRankData) && Intrinsics.areEqual(this.shopCardInfo, endingPageGuideCardInfo.shopCardInfo) && Intrinsics.areEqual(this.safeCardInfo, endingPageGuideCardInfo.safeCardInfo) && Intrinsics.areEqual(this.vipLiveEndData, endingPageGuideCardInfo.vipLiveEndData);
    }

    public int hashCode() {
        Long l = this.cardType;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        EcomWindowRankGuideCardData ecomWindowRankGuideCardData = this.windowRankData;
        int iHashCode2 = (iHashCode + (ecomWindowRankGuideCardData == null ? 0 : ecomWindowRankGuideCardData.hashCode())) * 31;
        EndingPageShopCardInfo endingPageShopCardInfo = this.shopCardInfo;
        int iHashCode3 = (iHashCode2 + (endingPageShopCardInfo == null ? 0 : endingPageShopCardInfo.hashCode())) * 31;
        SafeCardInfo safeCardInfo = this.safeCardInfo;
        int iHashCode4 = (iHashCode3 + (safeCardInfo == null ? 0 : safeCardInfo.hashCode())) * 31;
        VipLiveEndData vipLiveEndData = this.vipLiveEndData;
        return iHashCode4 + (vipLiveEndData != null ? vipLiveEndData.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EndingPageGuideCardInfo(cardType=");
        sb.append(this.cardType);
        sb.append(", windowRankData=");
        sb.append(this.windowRankData);
        sb.append(", shopCardInfo=");
        sb.append(this.shopCardInfo);
        sb.append(", safeCardInfo=");
        sb.append(this.safeCardInfo);
        sb.append(", vipLiveEndData=");
        sb.append(this.vipLiveEndData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getCardType() {
        return this.cardType;
    }

    public final SafeCardInfo getSafeCardInfo() {
        return this.safeCardInfo;
    }

    public final EndingPageShopCardInfo getShopCardInfo() {
        return this.shopCardInfo;
    }

    public final VipLiveEndData getVipLiveEndData() {
        return this.vipLiveEndData;
    }

    public final EcomWindowRankGuideCardData getWindowRankData() {
        return this.windowRankData;
    }

    public EndingPageGuideCardInfo() {
        this(0L, null, null, null, null);
    }

    public EndingPageGuideCardInfo(Long l, EcomWindowRankGuideCardData ecomWindowRankGuideCardData, EndingPageShopCardInfo endingPageShopCardInfo, SafeCardInfo safeCardInfo, VipLiveEndData vipLiveEndData) {
        this.cardType = l;
        this.windowRankData = ecomWindowRankGuideCardData;
        this.shopCardInfo = endingPageShopCardInfo;
        this.safeCardInfo = safeCardInfo;
        this.vipLiveEndData = vipLiveEndData;
    }
}
