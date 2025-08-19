package com.bytedance.android.dynamic.model;

import X.C948510agI;
import X.C948750agg;
import X.C949330ahc;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;

/* loaded from: classes16.dex */
public final class HTSLiveHistoryPrecipitationDetail implements Cloneable {

    @SerializedName("chat_data")
    public final C948510agI chatData;

    @SerializedName("ecom_explain_replay_list")
    public final ArrayList<C948750agg> ecomExplainReplayList;

    @SerializedName("end_time")
    public final Long endTime;

    @SerializedName("fold_count")
    public final Long foldCount;

    @SerializedName("fold_max_time")
    public final Long foldMaxTime;

    @SerializedName("is_hide")
    public Boolean isHide;

    @SerializedName("moment_list")
    public final ArrayList<C948750agg> momentList;

    @SerializedName("paid_live_type")
    public final Integer paidLiveType;

    @SerializedName("record_list")
    public final ArrayList<C948750agg> recordList;

    @SerializedName("recreation_moment_list")
    public final ArrayList<C948750agg> recreationMomentList;

    @SerializedName("replay_list")
    public final ArrayList<C948750agg> replayList;

    @SerializedName("room_id")
    public final Long roomId;

    @SerializedName("room_id_str")
    public final String roomIdStr;

    @SerializedName("start_time")
    public final Long startTime;

    @SerializedName("subscribe_type")
    public final Integer subscribeType;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("total_user")
    public final Long totalUser;

    @SerializedName("type")
    public final HTSLiveHistoryType type;

    @SerializedName("unpublish_moment_list")
    public final ArrayList<C948750agg> unpublishMomentList;

    @SerializedName("unpublish_recreation_moment_list")
    public final ArrayList<C948750agg> unpublishRecreationMomentList;

    @SerializedName("unpublish_replay_list")
    public final ArrayList<C948750agg> unpublishReplayList;

    @SerializedName("video_fragment_stats")
    public final C949330ahc videoFragmentStats;

    public final C948510agI getChatData() {
        return this.chatData;
    }

    public final ArrayList<C948750agg> getEcomExplainReplayList() {
        return this.ecomExplainReplayList;
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final Long getFoldCount() {
        return this.foldCount;
    }

    public final Long getFoldMaxTime() {
        return this.foldMaxTime;
    }

    public final ArrayList<C948750agg> getMomentList() {
        return this.momentList;
    }

    public final Integer getPaidLiveType() {
        return this.paidLiveType;
    }

    public final ArrayList<C948750agg> getRecordList() {
        return this.recordList;
    }

    public final ArrayList<C948750agg> getRecreationMomentList() {
        return this.recreationMomentList;
    }

    public final ArrayList<C948750agg> getReplayList() {
        return this.replayList;
    }

    public final Long getRoomId() {
        return this.roomId;
    }

    public final String getRoomIdStr() {
        return this.roomIdStr;
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public final Integer getSubscribeType() {
        return this.subscribeType;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Long getTotalUser() {
        return this.totalUser;
    }

    public final HTSLiveHistoryType getType() {
        return this.type;
    }

    public final ArrayList<C948750agg> getUnpublishMomentList() {
        return this.unpublishMomentList;
    }

    public final ArrayList<C948750agg> getUnpublishRecreationMomentList() {
        return this.unpublishRecreationMomentList;
    }

    public final ArrayList<C948750agg> getUnpublishReplayList() {
        return this.unpublishReplayList;
    }

    public final C949330ahc getVideoFragmentStats() {
        return this.videoFragmentStats;
    }

    public final Boolean isHide() {
        return this.isHide;
    }

    public Object clone() {
        return super.clone();
    }

    public HTSLiveHistoryPrecipitationDetail() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setHide(Boolean bool) {
        this.isHide = bool;
    }

    public HTSLiveHistoryPrecipitationDetail(Long l, Long l2, Long l3, String str, Boolean bool, ArrayList<C948750agg> arrayList, ArrayList<C948750agg> arrayList2, ArrayList<C948750agg> arrayList3, Long l4, ArrayList<C948750agg> arrayList4, ArrayList<C948750agg> arrayList5, HTSLiveHistoryType hTSLiveHistoryType, Long l5, Long l6, String str2, ArrayList<C948750agg> arrayList6, ArrayList<C948750agg> arrayList7, C949330ahc c949330ahc, Integer num, C948510agI c948510agI, Integer num2, ArrayList<C948750agg> arrayList8) {
        this.startTime = l;
        this.endTime = l2;
        this.roomId = l3;
        this.title = str;
        this.isHide = bool;
        this.momentList = arrayList;
        this.recordList = arrayList2;
        this.replayList = arrayList3;
        this.totalUser = l4;
        this.unpublishMomentList = arrayList4;
        this.unpublishReplayList = arrayList5;
        this.type = hTSLiveHistoryType;
        this.foldCount = l5;
        this.foldMaxTime = l6;
        this.roomIdStr = str2;
        this.recreationMomentList = arrayList6;
        this.unpublishRecreationMomentList = arrayList7;
        this.videoFragmentStats = c949330ahc;
        this.paidLiveType = num;
        this.chatData = c948510agI;
        this.subscribeType = num2;
        this.ecomExplainReplayList = arrayList8;
    }
}
