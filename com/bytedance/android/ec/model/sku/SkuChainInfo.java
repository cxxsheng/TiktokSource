package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuChainInfo implements Serializable {

    @SerializedName("action_type")
    public final String actionType;

    @SerializedName("biz_campaign_type")
    public final String bizCampaignType;

    @SerializedName("channel_id")
    public final String channelId;

    @SerializedName("channel_type")
    public final Integer channelType;

    @SerializedName("enter_from")
    public final String enterFrom;

    @SerializedName("marketing_channel")
    public final String marketingChannel;

    @SerializedName("scene_type")
    public final String sceneType;

    @SerializedName("toutiao_app_id")
    public final Integer touTiaoAppId;

    public final SkuChainInfo copy(String str, String str2, String str3, String str4, Integer num, String str5, String str6, Integer num2) {
        return new SkuChainInfo(str, str2, str3, str4, num, str5, str6, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuChainInfo)) {
            return false;
        }
        SkuChainInfo skuChainInfo = (SkuChainInfo) obj;
        return Intrinsics.areEqual(this.actionType, skuChainInfo.actionType) && Intrinsics.areEqual(this.sceneType, skuChainInfo.sceneType) && Intrinsics.areEqual(this.marketingChannel, skuChainInfo.marketingChannel) && Intrinsics.areEqual(this.channelId, skuChainInfo.channelId) && Intrinsics.areEqual(this.channelType, skuChainInfo.channelType) && Intrinsics.areEqual(this.enterFrom, skuChainInfo.enterFrom) && Intrinsics.areEqual(this.bizCampaignType, skuChainInfo.bizCampaignType) && Intrinsics.areEqual(this.touTiaoAppId, skuChainInfo.touTiaoAppId);
    }

    public int hashCode() {
        String str = this.actionType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.sceneType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.marketingChannel;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.channelId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.channelType;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.enterFrom;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.bizCampaignType;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num2 = this.touTiaoAppId;
        return iHashCode7 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkuChainInfo(actionType=");
        sb.append(this.actionType);
        sb.append(", sceneType=");
        sb.append(this.sceneType);
        sb.append(", marketingChannel=");
        sb.append(this.marketingChannel);
        sb.append(", channelId=");
        sb.append(this.channelId);
        sb.append(", channelType=");
        sb.append(this.channelType);
        sb.append(", enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", bizCampaignType=");
        sb.append(this.bizCampaignType);
        sb.append(", touTiaoAppId=");
        sb.append(this.touTiaoAppId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getActionType() {
        return this.actionType;
    }

    public final String getBizCampaignType() {
        return this.bizCampaignType;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final Integer getChannelType() {
        return this.channelType;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getMarketingChannel() {
        return this.marketingChannel;
    }

    public final String getSceneType() {
        return this.sceneType;
    }

    public final Integer getTouTiaoAppId() {
        return this.touTiaoAppId;
    }

    public SkuChainInfo() {
        this(null, null, null, null, null, null, null, null);
    }

    public SkuChainInfo(String str, String str2, String str3, String str4, Integer num, String str5, String str6, Integer num2) {
        this.actionType = str;
        this.sceneType = str2;
        this.marketingChannel = str3;
        this.channelId = str4;
        this.channelType = num;
        this.enterFrom = str5;
        this.bizCampaignType = str6;
        this.touTiaoAppId = num2;
    }
}
