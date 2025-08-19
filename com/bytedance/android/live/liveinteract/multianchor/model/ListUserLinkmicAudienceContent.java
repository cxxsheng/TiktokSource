package com.bytedance.android.live.liveinteract.multianchor.model;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.liveinteract.multianchor.model.IMicDress;
import com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.Linkmic2DAvatar;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class ListUserLinkmicAudienceContent extends FlexModelBase<IListUserLinkMicAudienceContentBridge> implements IListUserLinkMicAudienceContentBridge {

    @SerializedName("ai_guest_type")
    public int aiGuestType;

    @SerializedName("chorus_guest_status")
    public long chorusGuestStatus;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @IgnoreProtoFieldCheck
    @SerializedName("in_waiting_list")
    public boolean isInWaitingList;

    @IgnoreProtoFieldCheck
    @SerializedName("linkmic_2d_avatar")
    public Linkmic2DAvatar linkmic2DAvatar;

    @SerializedName(Constants.APP_ID)
    public long mAppId;

    @SerializedName("client_version")
    public long mClientVersion;

    @SerializedName("current_time")
    public long mCurrentTime;

    @SerializedName("device_platform")
    public String mDevicePlatform;

    @SerializedName("expected_leave_time")
    public long mExpectLeaveTime;

    @SerializedName("fan_ticket")
    public long mFanTicket;

    @SerializedName("fan_ticket_fuzzy_str")
    public String mFanTicketFuzzyStr;

    @SerializedName("fan_ticket_real_str")
    public String mFanTicketRealStr;

    @SerializedName("is_anonymous")
    public boolean mIsAnonymous;

    @SerializedName("is_enlarged")
    public boolean mIsEnlarged;

    @SerializedName("host_permission")
    public boolean mIsHost;

    @SerializedName("join_channel_time")
    public long mJoinChannelTime;

    @SerializedName("list_user_role")
    public int mListUserRole;

    @SerializedName("paid_count")
    public long mPaidCount;

    @SerializedName("self_discipline_duration")
    public long mSelfDisciplineDurationTime;

    @SerializedName("mic_dress")
    public MicDress micDress;

    @SerializedName("origin_link_type")
    public long originLinkType;

    @SerializedName("rank_contributor_ids")
    public List<Long> rankUserIds;

    @SerializedName("rank_contributor_open_ids")
    public List<String> rankUserOpenIds;

    @SerializedName("self_discipline_start_time_ms")
    public long selfDisciplineStartTime;

    @SerializedName("self_discripline_target_duration")
    public long selfDisciplineTargetDuration;

    @SerializedName("themed_competition_role")
    public int themedCompetitionRole;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public int getAiGuestType() {
        return this.aiGuestType;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public long getAppId() {
        return this.mAppId;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public long getChorusGuestStatus() {
        return this.chorusGuestStatus;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public long getClientVersion() {
        return this.mClientVersion;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public long getCurrentTime() {
        return this.mCurrentTime;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public String getDevicePlatform() {
        return this.mDevicePlatform;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public long getExpectLeaveTime() {
        return this.mExpectLeaveTime;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public long getFanTicket() {
        return this.mFanTicket;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public String getFanTicketFuzzyStr() {
        return this.mFanTicketFuzzyStr;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public String getFanTicketRealStr() {
        return this.mFanTicketRealStr;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public long getJoinChannelTime() {
        return this.mJoinChannelTime;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public Linkmic2DAvatar getLinkmic2DAvatar() {
        return this.linkmic2DAvatar;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public int getListUserRole() {
        return this.mListUserRole;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public IMicDress getMicDress() {
        return this.micDress;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public long getOriginLinkType() {
        return this.originLinkType;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public long getPaidCount() {
        return this.mPaidCount;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public long getSelfDisciplineDurationTime() {
        return this.mSelfDisciplineDurationTime;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public long getSelfDisciplineStartTime() {
        return this.selfDisciplineStartTime;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public long getSelfDisciplineTargetDuration() {
        return this.selfDisciplineTargetDuration;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public int getThemedCompetitionRole() {
        return this.themedCompetitionRole;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public boolean isAnonymous() {
        return this.mIsAnonymous;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public boolean isEnlarged() {
        return this.mIsEnlarged;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public boolean isHost() {
        return this.mIsHost;
    }

    public ListUserLinkmicAudienceContent() {
        super(IListUserLinkMicAudienceContentBridge.class);
    }

    public List<String> getRankUserIdStrList() {
        return UserIdCompat.CC.userIds(this.rankUserIds, this.rankUserOpenIds);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public List<String> getRankUserIds() {
        return UserIdCompat.CC.userIds(this.rankUserIds, this.rankUserOpenIds);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public void setAiGuestType(int i) {
        this.aiGuestType = i;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public void setAppId(long j) {
        this.mAppId = j;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public void setChorusGuestStatus(long j) {
        this.chorusGuestStatus = j;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public void setClientVersion(long j) {
        this.mClientVersion = j;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public void setCurrentTime(long j) {
        this.mCurrentTime = j;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public void setDevicePlatform(String str) {
        this.mDevicePlatform = str;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public void setExpectLeaveTime(long j) {
        this.mExpectLeaveTime = j;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public void setFanTicket(long j) {
        this.mFanTicket = j;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public void setFanTicketFuzzyStr(String str) {
        this.mFanTicketFuzzyStr = str;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public void setFanTicketRealStr(String str) {
        this.mFanTicketRealStr = str;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public void setHost(boolean z) {
        this.mIsHost = z;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public void setJoinChannelTime(long j) {
        this.mJoinChannelTime = j;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public void setLinkmic2DAvatar(Linkmic2DAvatar linkmic2DAvatar) {
        this.linkmic2DAvatar = linkmic2DAvatar;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public void setListUserRole(int i) {
        this.mListUserRole = i;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public void setOriginLinkType(long j) {
        this.originLinkType = j;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public void setSelfDisciplineDurationTime(long j) {
        this.mSelfDisciplineDurationTime = j;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public void setSelfDisciplineTargetDuration(long j) {
        this.selfDisciplineTargetDuration = j;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public void setThemedCompetitionRole(int i) {
        this.themedCompetitionRole = i;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public void setMicDress(IMicDress iMicDress) {
        this.micDress = (MicDress) iMicDress;
    }
}
