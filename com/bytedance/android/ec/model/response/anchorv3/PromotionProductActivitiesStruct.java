package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.android.ec.model.PromotionDepositPresaleActivity;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class PromotionProductActivitiesStruct implements Serializable {

    @SerializedName("inner_flow_activity_style")
    public int activityStyle;

    @SerializedName("appoint_activity")
    public PromotionAppointment appointActivity;

    @SerializedName("auction_activity")
    public AuctionInfoStruct auctionActivity;

    @SerializedName("common_girdle")
    public CommonGirdleStruct commonGirdle;

    @SerializedName("common_girdle_v2")
    public CommonGirdleStructV2 commonGirdleV2;

    @SerializedName("deposit_presale_activity")
    public PromotionDepositPresaleActivity depositPresaleActivity;

    @SerializedName("group_info")
    public GroupInfo groupInfoActivity;

    @SerializedName("ip_activity")
    public PromotionIPActivity ipActivity;

    @SerializedName("member_sample")
    public MemberSampleActivityStruct memberSample;

    @SerializedName("mf_promotion_event")
    public MFPromotionEvent mfPromotionEvent;

    @SerializedName("n_group_buy_info")
    public GroupInfo nGroupInfoActivity;

    @SerializedName("platform_banner_activity")
    public PromotionMarketFloor platformBannerActivity;

    @SerializedName("platform_text_activity")
    public PromotionMarketFloor platformTextActivity;

    @SerializedName("presale_activity")
    public PromotionPreSale presaleActivity;

    @SerializedName("qualification_buy")
    public final QualificationBuyStruct qualificationBuy;

    @SerializedName("sec_kill_activity")
    public SeckillInfo secKillActivity;

    @SerializedName("subsidized_activity")
    public PromotionSubsidizedActivity subsidizedActivity;

    public final int getActivityStyle() {
        return this.activityStyle;
    }

    public final PromotionAppointment getAppointActivity() {
        return this.appointActivity;
    }

    public final AuctionInfoStruct getAuctionActivity() {
        return this.auctionActivity;
    }

    public final CommonGirdleStruct getCommonGirdle() {
        return this.commonGirdle;
    }

    public final CommonGirdleStructV2 getCommonGirdleV2() {
        return this.commonGirdleV2;
    }

    public final PromotionDepositPresaleActivity getDepositPresaleActivity() {
        return this.depositPresaleActivity;
    }

    public final GroupInfo getGroupInfoActivity() {
        return this.groupInfoActivity;
    }

    public final PromotionIPActivity getIpActivity() {
        return this.ipActivity;
    }

    public final MemberSampleActivityStruct getMemberSample() {
        return this.memberSample;
    }

    public final MFPromotionEvent getMfPromotionEvent() {
        return this.mfPromotionEvent;
    }

    public final GroupInfo getNGroupInfoActivity() {
        return this.nGroupInfoActivity;
    }

    public final PromotionMarketFloor getPlatformBannerActivity() {
        return this.platformBannerActivity;
    }

    public final PromotionMarketFloor getPlatformTextActivity() {
        return this.platformTextActivity;
    }

    public final PromotionPreSale getPresaleActivity() {
        return this.presaleActivity;
    }

    public final QualificationBuyStruct getQualificationBuy() {
        return this.qualificationBuy;
    }

    public final SeckillInfo getSecKillActivity() {
        return this.secKillActivity;
    }

    public final PromotionSubsidizedActivity getSubsidizedActivity() {
        return this.subsidizedActivity;
    }

    public final void setActivityStyle(int i) {
        this.activityStyle = i;
    }

    public final void setAppointActivity(PromotionAppointment promotionAppointment) {
        this.appointActivity = promotionAppointment;
    }

    public final void setAuctionActivity(AuctionInfoStruct auctionInfoStruct) {
        this.auctionActivity = auctionInfoStruct;
    }

    public final void setCommonGirdle(CommonGirdleStruct commonGirdleStruct) {
        this.commonGirdle = commonGirdleStruct;
    }

    public final void setCommonGirdleV2(CommonGirdleStructV2 commonGirdleStructV2) {
        this.commonGirdleV2 = commonGirdleStructV2;
    }

    public final void setDepositPresaleActivity(PromotionDepositPresaleActivity promotionDepositPresaleActivity) {
        this.depositPresaleActivity = promotionDepositPresaleActivity;
    }

    public final void setGroupInfoActivity(GroupInfo groupInfo) {
        this.groupInfoActivity = groupInfo;
    }

    public final void setIpActivity(PromotionIPActivity promotionIPActivity) {
        this.ipActivity = promotionIPActivity;
    }

    public final void setMemberSample(MemberSampleActivityStruct memberSampleActivityStruct) {
        this.memberSample = memberSampleActivityStruct;
    }

    public final void setMfPromotionEvent(MFPromotionEvent mFPromotionEvent) {
        this.mfPromotionEvent = mFPromotionEvent;
    }

    public final void setNGroupInfoActivity(GroupInfo groupInfo) {
        this.nGroupInfoActivity = groupInfo;
    }

    public final void setPlatformBannerActivity(PromotionMarketFloor promotionMarketFloor) {
        this.platformBannerActivity = promotionMarketFloor;
    }

    public final void setPlatformTextActivity(PromotionMarketFloor promotionMarketFloor) {
        this.platformTextActivity = promotionMarketFloor;
    }

    public final void setPresaleActivity(PromotionPreSale promotionPreSale) {
        this.presaleActivity = promotionPreSale;
    }

    public final void setSecKillActivity(SeckillInfo seckillInfo) {
        this.secKillActivity = seckillInfo;
    }

    public final void setSubsidizedActivity(PromotionSubsidizedActivity promotionSubsidizedActivity) {
        this.subsidizedActivity = promotionSubsidizedActivity;
    }
}
