package com.bytedance.android.ec.store.repository.dto;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MarketingDataDTO implements Serializable {

    @SerializedName("card_type")
    public final Integer cardType;

    @SerializedName("return_reward")
    public final String returnReward;

    @SerializedName("return_reward_prefix")
    public final String returnRewardPrefix;

    @SerializedName("return_reward_unit")
    public final String returnRewardUnit;

    @SerializedName("trans_meta")
    public final String transMeta;

    public final MarketingDataDTO copy(String str, String str2, String str3, String str4, Integer num) {
        return new MarketingDataDTO(str, str2, str3, str4, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MarketingDataDTO)) {
            return false;
        }
        MarketingDataDTO marketingDataDTO = (MarketingDataDTO) obj;
        return Intrinsics.areEqual(this.returnReward, marketingDataDTO.returnReward) && Intrinsics.areEqual(this.returnRewardPrefix, marketingDataDTO.returnRewardPrefix) && Intrinsics.areEqual(this.returnRewardUnit, marketingDataDTO.returnRewardUnit) && Intrinsics.areEqual(this.transMeta, marketingDataDTO.transMeta) && Intrinsics.areEqual(this.cardType, marketingDataDTO.cardType);
    }

    public int hashCode() {
        String str = this.returnReward;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.returnRewardPrefix;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.returnRewardUnit;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.transMeta;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.cardType;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MarketingDataDTO(returnReward=");
        sb.append(this.returnReward);
        sb.append(", returnRewardPrefix=");
        sb.append(this.returnRewardPrefix);
        sb.append(", returnRewardUnit=");
        sb.append(this.returnRewardUnit);
        sb.append(", transMeta=");
        sb.append(this.transMeta);
        sb.append(", cardType=");
        sb.append(this.cardType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getCardType() {
        return this.cardType;
    }

    public final String getReturnReward() {
        return this.returnReward;
    }

    public final String getReturnRewardPrefix() {
        return this.returnRewardPrefix;
    }

    public final String getReturnRewardUnit() {
        return this.returnRewardUnit;
    }

    public final String getTransMeta() {
        return this.transMeta;
    }

    public MarketingDataDTO() {
        this(null, null, null, null, null);
    }

    public MarketingDataDTO(String str, String str2, String str3, String str4, Integer num) {
        this.returnReward = str;
        this.returnRewardPrefix = str2;
        this.returnRewardUnit = str3;
        this.transMeta = str4;
        this.cardType = num;
    }
}
