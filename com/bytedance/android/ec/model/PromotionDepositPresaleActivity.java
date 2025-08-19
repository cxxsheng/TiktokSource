package com.bytedance.android.ec.model;

import X.C339550DCs;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class PromotionDepositPresaleActivity implements Serializable {
    public static final C339550DCs Companion = new Object() { // from class: X.0DCs
    };

    @SerializedName("appoint_count")
    public int appointCount;

    @SerializedName("appoint_status")
    public int appointStatus;

    @SerializedName("begin_time")
    public final long beginTime;

    @SerializedName("bg_logo_picture")
    public ECUrlModel bgLogoPicture;

    @SerializedName("bg_picture")
    public ECUrlModel bgPicture;

    @SerializedName("campaign_id")
    public final long campaignId;

    @SerializedName("current_time")
    public final long currentTime;

    @SerializedName("deposit_price")
    public final long depositPrice;

    @SerializedName("end_time")
    public final long endTime;

    @SerializedName("prefix")
    public String prefix;

    @SerializedName("rest_begin_time")
    public final long restBeginTime;

    @SerializedName("rest_end_time")
    public final long restEndTime;

    @SerializedName("style")
    public int style;

    public final int getAppointCount() {
        return this.appointCount;
    }

    public final int getAppointStatus() {
        return this.appointStatus;
    }

    public final long getBeginTime() {
        return this.beginTime;
    }

    public final ECUrlModel getBgLogoPicture() {
        return this.bgLogoPicture;
    }

    public final ECUrlModel getBgPicture() {
        return this.bgPicture;
    }

    public final long getCampaignId() {
        return this.campaignId;
    }

    public final long getCurrentTime() {
        return this.currentTime;
    }

    public final long getDepositPrice() {
        return this.depositPrice;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final String getPrefix() {
        return this.prefix;
    }

    public final long getRestBeginTime() {
        return this.restBeginTime;
    }

    public final long getRestEndTime() {
        return this.restEndTime;
    }

    public final int getStyle() {
        return this.style;
    }

    public final void setAppointCount(int i) {
        this.appointCount = i;
    }

    public final void setAppointStatus(int i) {
        this.appointStatus = i;
    }

    public final void setBgLogoPicture(ECUrlModel eCUrlModel) {
        this.bgLogoPicture = eCUrlModel;
    }

    public final void setBgPicture(ECUrlModel eCUrlModel) {
        this.bgPicture = eCUrlModel;
    }

    public final void setPrefix(String str) {
        this.prefix = str;
    }

    public final void setStyle(int i) {
        this.style = i;
    }
}
