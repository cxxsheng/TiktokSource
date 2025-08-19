package com.bytedance.android.ec.model.response;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.PromotionBenefitLabel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECPromotionLotteryInfo implements Serializable {

    @SerializedName("activity_id")
    public final String activityId;

    @SerializedName("benefit_label")
    public final PromotionBenefitLabel benefitLabel;

    @SerializedName("button_label")
    public final String buttonLabel;

    @SerializedName("buy_time")
    public final long buyTime;

    @SerializedName("elastic_title")
    public final String elasticTitle;

    @SerializedName("jump_url")
    public final String jumpUrl;

    @SerializedName("lottery_type")
    public final int lotteryType;

    @SerializedName("open_time")
    public final long openTime;

    @SerializedName("result_label")
    public final String resultLabel;

    @SerializedName("server_time")
    public final long serverTime;

    @SerializedName("short_pic")
    public final ECUrlModel shortPic;

    @SerializedName("task_type")
    public final int taskType;

    @SerializedName("text")
    public final List<String> text;

    @SerializedName("user_activity_status")
    public final int userActivityStatus;

    @SerializedName("win_record_id")
    public final String winRecordId;

    public final ECPromotionLotteryInfo copy(String str, int i, int i2, long j, long j2, int i3, String str2, String str3, String str4, List<String> list, String str5, ECUrlModel eCUrlModel, long j3, String str6, PromotionBenefitLabel promotionBenefitLabel) {
        return new ECPromotionLotteryInfo(str, i, i2, j, j2, i3, str2, str3, str4, list, str5, eCUrlModel, j3, str6, promotionBenefitLabel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECPromotionLotteryInfo)) {
            return false;
        }
        ECPromotionLotteryInfo eCPromotionLotteryInfo = (ECPromotionLotteryInfo) obj;
        return Intrinsics.areEqual(this.activityId, eCPromotionLotteryInfo.activityId) && this.lotteryType == eCPromotionLotteryInfo.lotteryType && this.taskType == eCPromotionLotteryInfo.taskType && this.openTime == eCPromotionLotteryInfo.openTime && this.serverTime == eCPromotionLotteryInfo.serverTime && this.userActivityStatus == eCPromotionLotteryInfo.userActivityStatus && Intrinsics.areEqual(this.winRecordId, eCPromotionLotteryInfo.winRecordId) && Intrinsics.areEqual(this.resultLabel, eCPromotionLotteryInfo.resultLabel) && Intrinsics.areEqual(this.buttonLabel, eCPromotionLotteryInfo.buttonLabel) && Intrinsics.areEqual(this.text, eCPromotionLotteryInfo.text) && Intrinsics.areEqual(this.jumpUrl, eCPromotionLotteryInfo.jumpUrl) && Intrinsics.areEqual(this.shortPic, eCPromotionLotteryInfo.shortPic) && this.buyTime == eCPromotionLotteryInfo.buyTime && Intrinsics.areEqual(this.elasticTitle, eCPromotionLotteryInfo.elasticTitle) && Intrinsics.areEqual(this.benefitLabel, eCPromotionLotteryInfo.benefitLabel);
    }

    public int hashCode() {
        String str = this.activityId;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.lotteryType) * 31) + this.taskType) * 31;
        long j = this.openTime;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.serverTime;
        int i2 = (((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.userActivityStatus) * 31;
        String str2 = this.winRecordId;
        int iHashCode2 = (i2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.resultLabel;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.buttonLabel;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list = this.text;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.jumpUrl;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.shortPic;
        int iHashCode7 = eCUrlModel == null ? 0 : eCUrlModel.hashCode();
        long j3 = this.buyTime;
        int i3 = (((iHashCode6 + iHashCode7) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        String str6 = this.elasticTitle;
        int iHashCode8 = (i3 + (str6 == null ? 0 : str6.hashCode())) * 31;
        PromotionBenefitLabel promotionBenefitLabel = this.benefitLabel;
        return iHashCode8 + (promotionBenefitLabel != null ? promotionBenefitLabel.hashCode() : 0);
    }

    public String toString() {
        return "ECPromotionLotteryInfo(activityId=" + this.activityId + ", lotteryType=" + this.lotteryType + ", taskType=" + this.taskType + ", openTime=" + this.openTime + ", serverTime=" + this.serverTime + ", userActivityStatus=" + this.userActivityStatus + ", winRecordId=" + this.winRecordId + ", resultLabel=" + this.resultLabel + ", buttonLabel=" + this.buttonLabel + ", text=" + this.text + ", jumpUrl=" + this.jumpUrl + ", shortPic=" + this.shortPic + ", buyTime=" + this.buyTime + ", elasticTitle=" + this.elasticTitle + ", benefitLabel=" + this.benefitLabel + ')';
    }

    public final String getActivityId() {
        return this.activityId;
    }

    public final PromotionBenefitLabel getBenefitLabel() {
        return this.benefitLabel;
    }

    public final String getButtonLabel() {
        return this.buttonLabel;
    }

    public final long getBuyTime() {
        return this.buyTime;
    }

    public final String getElasticTitle() {
        return this.elasticTitle;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final int getLotteryType() {
        return this.lotteryType;
    }

    public final long getOpenTime() {
        return this.openTime;
    }

    public final String getResultLabel() {
        return this.resultLabel;
    }

    public final long getServerTime() {
        return this.serverTime;
    }

    public final ECUrlModel getShortPic() {
        return this.shortPic;
    }

    public final int getTaskType() {
        return this.taskType;
    }

    public final List<String> getText() {
        return this.text;
    }

    public final int getUserActivityStatus() {
        return this.userActivityStatus;
    }

    public final String getWinRecordId() {
        return this.winRecordId;
    }

    public ECPromotionLotteryInfo() {
        this(null, 0, 0, 0L, 0L, 0, null, null, null, null, null, null, 0L, null, null);
    }

    public ECPromotionLotteryInfo(String str, int i, int i2, long j, long j2, int i3, String str2, String str3, String str4, List<String> list, String str5, ECUrlModel eCUrlModel, long j3, String str6, PromotionBenefitLabel promotionBenefitLabel) {
        this.activityId = str;
        this.lotteryType = i;
        this.taskType = i2;
        this.openTime = j;
        this.serverTime = j2;
        this.userActivityStatus = i3;
        this.winRecordId = str2;
        this.resultLabel = str3;
        this.buttonLabel = str4;
        this.text = list;
        this.jumpUrl = str5;
        this.shortPic = eCUrlModel;
        this.buyTime = j3;
        this.elasticTitle = str6;
        this.benefitLabel = promotionBenefitLabel;
    }
}
