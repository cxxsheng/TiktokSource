package com.bytedance.android.dynamic.model;

import X.C0A26;
import X.C265690AMq;
import X.C948740agf;
import X.C948760agh;
import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* loaded from: classes16.dex */
public final class HTSLiveLiveDynamicDetailsForAudienceData implements Cloneable {

    @SerializedName("anchor_avatar")
    public final IImageModel anchorAvatar;

    @SerializedName("anchor_nick_name")
    public final String anchorNickName;

    @SerializedName("announcement_data")
    public final ArrayList<C948740agf> announcementData;

    @SerializedName("appointment_share_switch")
    public final Integer appointmentShareSwitch;

    @SerializedName("banner")
    public final ArrayList<C0A26> banner;

    @SerializedName("has_more")
    public Boolean hasMore;

    @SerializedName("hide_all_history")
    public final Boolean hideAllHistory;

    @SerializedName("history_data")
    public ArrayList<HTSLiveHistoryPrecipitationDetail> historyData;

    @SerializedName("is_fans")
    public final Integer isFans;

    @SerializedName("max_time")
    public Long maxTime;

    @SerializedName("paid_live")
    public final HTSLivePaidLiveContainer paidLive;

    @SerializedName("preview_data")
    public final ArrayList<C265690AMq> previewData;

    @SerializedName("push_status")
    public Long pushStatus;

    @SerializedName("recent_replay")
    public final ArrayList<C948760agh> recentReplay;

    public final IImageModel getAnchorAvatar() {
        return this.anchorAvatar;
    }

    public final String getAnchorNickName() {
        return this.anchorNickName;
    }

    public final ArrayList<C948740agf> getAnnouncementData() {
        return this.announcementData;
    }

    public final Integer getAppointmentShareSwitch() {
        return this.appointmentShareSwitch;
    }

    public final ArrayList<C0A26> getBanner() {
        return this.banner;
    }

    public final Boolean getHasMore() {
        return this.hasMore;
    }

    public final Boolean getHideAllHistory() {
        return this.hideAllHistory;
    }

    public final ArrayList<HTSLiveHistoryPrecipitationDetail> getHistoryData() {
        return this.historyData;
    }

    public final Long getMaxTime() {
        return this.maxTime;
    }

    public final HTSLivePaidLiveContainer getPaidLive() {
        return this.paidLive;
    }

    public final ArrayList<C265690AMq> getPreviewData() {
        return this.previewData;
    }

    public final Long getPushStatus() {
        return this.pushStatus;
    }

    public final ArrayList<C948760agh> getRecentReplay() {
        return this.recentReplay;
    }

    public final Integer isFans() {
        return this.isFans;
    }

    public Object clone() {
        return super.clone();
    }

    public HTSLiveLiveDynamicDetailsForAudienceData() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setHasMore(Boolean bool) {
        this.hasMore = bool;
    }

    public final void setHistoryData(ArrayList<HTSLiveHistoryPrecipitationDetail> arrayList) {
        this.historyData = arrayList;
    }

    public final void setMaxTime(Long l) {
        this.maxTime = l;
    }

    public final void setPushStatus(Long l) {
        this.pushStatus = l;
    }

    public HTSLiveLiveDynamicDetailsForAudienceData(Long l, Boolean bool, Long l2, ArrayList<C948740agf> arrayList, ArrayList<C265690AMq> arrayList2, ArrayList<HTSLiveHistoryPrecipitationDetail> arrayList3, Boolean bool2, String str, IImageModel iImageModel, ArrayList<C0A26> arrayList4, HTSLivePaidLiveContainer hTSLivePaidLiveContainer, Integer num, Integer num2, ArrayList<C948760agh> arrayList5) {
        this.maxTime = l;
        this.hasMore = bool;
        this.pushStatus = l2;
        this.announcementData = arrayList;
        this.previewData = arrayList2;
        this.historyData = arrayList3;
        this.hideAllHistory = bool2;
        this.anchorNickName = str;
        this.anchorAvatar = iImageModel;
        this.banner = arrayList4;
        this.paidLive = hTSLivePaidLiveContainer;
        this.appointmentShareSwitch = num;
        this.isFans = num2;
        this.recentReplay = arrayList5;
    }
}
