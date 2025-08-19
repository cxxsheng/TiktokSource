package com.bytedance.android.live.liveinteract.plantform.model;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.multianchor.model.ListUserExtra;
import com.bytedance.android.live.liveinteract.multianchor.model.MicDress;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfo;
import com.bytedance.android.liveinteract.multianchor.model.IMicDress;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.Linkmic2DAvatar;
import com.bytedance.android.livesdk.message.model.IUserHighScoreSongTag;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.UserHighScoreSongTag;
import com.bytedance.android.livesdkapi.depend.model.live.linker.CityEffect;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ICityEffect;
import com.bytedance.android.livesdkapi.depend.model.live.linker.IMatchEffect;
import com.bytedance.android.livesdkapi.depend.model.live.linker.MatchEffect;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkPlayerInfo extends FlexModelBase<ILinkPlayerInfoBridge> implements ILinkUserInfo, Cloneable, ILinkPlayerInfoBridge {
    public transient String activeName;

    @SerializedName("add_price_time_ms")
    public long addPriceTime;
    public int aiGuestType;

    @IgnoreProtoFieldCheck
    @SerializedName("already_invited")
    public boolean alreadyInvited;

    @SerializedName(Constants.APP_ID)
    public long appId;

    @SerializedName("apply_type")
    public int applyTypeNew;
    public transient String buttonText;

    @SerializedName("chorus_guest_status")
    public long chorusGuestStatus;

    @IgnoreProtoFieldCheck
    @SerializedName("client_ui_position")
    public int clientUIPosition;

    @SerializedName("client_version")
    public long clientVersion;
    public transient String cornerMarkUrl;

    @SerializedName("device_platform")
    public String devicePlatform;

    @SerializedName("event_info")
    public ListUserEventInfo eventInfo;

    @SerializedName("fuzzy_fan_ticket")
    public String fuzzyFanTicket;

    @SerializedName("interested_type")
    public int[] interestedType;

    @SerializedName("invite_list_user_info")
    public InviteListUserInfo inviteListUserInfo;

    @SerializedName("invitee_type")
    public int inviteeType;

    @SerializedName("is_active")
    public boolean isActive;

    @SerializedName("is_add_price")
    public boolean isAddPrice;
    public boolean isAnchorPlayer;

    @SerializedName("is_anonymous")
    public boolean isAnonymous;
    public transient boolean isBackground;

    @IgnoreProtoFieldCheck
    @SerializedName("is_enlarged")
    public boolean isEnlarged;
    public transient boolean isHasApplied;
    public transient boolean isHasInvited;

    @SerializedName("host_permission")
    public boolean isHost;
    public transient boolean isInWaitingList;
    public transient boolean isInviting;
    public transient boolean isOpenSendGift;
    public Boolean isPaidUserLeave;
    public transient boolean isSelfBackground;
    public transient boolean isSelfPreOn;

    @SerializedName("join_teamfight_info")
    public TeamFightJoinTeamInfo joinTeamFightInfo;
    public transient long kSongUid;

    @IgnoreProtoFieldCheck
    @SerializedName("last_active_time_ms")
    public long lastActiveTimeMillis;

    @SerializedName("last_invited_time_ms")
    public long lastInvitedTimeMillis;

    @SerializedName("link_duration")
    public int linkDuration;

    @SerializedName("linked_list_user_info")
    public LinkedListUserInfo linkedListUserInfo;

    @IgnoreProtoFieldCheck
    @SerializedName("linkmic_2d_avatar")
    public Linkmic2DAvatar linkmic2DAvatar;

    @SerializedName("list_user_from_type")
    public int listUserFromType;

    @IgnoreProtoFieldCheck
    @SerializedName("list_user_role")
    public int listUserRole;

    @SerializedName("list_user_type")
    public int listUserType;

    @SerializedName("location")
    public String location;
    public transient int mApplyType;
    public transient CityEffect mCityEffect;

    @SerializedName("fan_ticket")
    public long mFanTicket;
    public transient String mFanTicketDisplayStr;
    public transient boolean mHasExposed;

    @SerializedName("linkmic_id_str")
    public String mInteractIdStr;
    public transient int mInteractingState;

    @SerializedName("invitor")
    public IBaseUser mInvitor;
    public transient boolean mIsJoinUser;
    public transient boolean mIsLinkRoomUser;
    public transient long mLinkRoomId;

    @SerializedName("link_status")
    public int mLinkStatus;

    @SerializedName("link_type")
    public int mLinkType;

    @IgnoreProtoFieldCheck
    @SerializedName("linkmic_unique_id")
    public String mLinkmicUniqueIdStr;
    public transient MatchEffect mMatchEffect;

    @SerializedName("modify_time")
    public long mModifyTime;

    @SerializedName("role_type")
    public int mRoleType;
    public transient int mRoomLinkSilenceStatus;
    public transient boolean mShowCityEffect;

    @SerializedName("user")
    public IBaseUser mUser;

    @SerializedName("mc_status")
    public long mcStatus;
    public int mediaType;
    public MicDress micDress;

    @SerializedName("mic_pos_tag_info")
    public MicPosTagInfo micPosTagInfo;

    @SerializedName("modify_time_in_nano")
    public long modifyTimeInNano;

    @IgnoreProtoFieldCheck
    @SerializedName("order_song_count")
    public long orderedSongCount;
    public long originLinkType;
    public Map.Entry<Long, ? extends IRoomLinkerContentBridge> otherRoomInfo;
    public transient boolean outOfDate;
    public long paidAmount;
    public long paidCount;

    @SerializedName("payed_money")
    public int paidMoney;
    public int positionType;

    @SerializedName("rank")
    public long rank;
    public long selfDisciplineDuration;
    public long selfDisciplineTargetDuration;

    @SerializedName("silence_status")
    public int silenceStatus;

    @SerializedName("song_list")
    public List<KtvMusic> songList;
    public int stats;

    @SerializedName("tag")
    public ListUserTag tag;

    @SerializedName("tags")
    public List<ListTag> tags;
    public transient int talkState;
    public int themedCompetitionRole;

    @IgnoreProtoFieldCheck
    @SerializedName("high_score_song_tag")
    public UserHighScoreSongTag userHighScoreSongTag;

    @SerializedName("user_position")
    public int userPosition;

    @SerializedName("user_relation_type")
    public long userRelationType;
    public transient int verifyStatus;

    @SerializedName("waiting_list_user_info")
    public WaitingListUserInfo waitingListUserInfo;

    public enum McStatus {
        UNKNOWN,
        KTV_HOST
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public boolean isSelfPreOn() {
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public long getLinkDuration() {
        return this.linkDuration;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public String getActiveName() {
        return this.activeName;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public long getAddPriceTime() {
        return this.addPriceTime;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public int getAiGuestType() {
        return this.aiGuestType;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public boolean getAlreadyInvited() {
        return this.alreadyInvited;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public long getAppId() {
        return this.appId;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public int getApplyType() {
        return this.mApplyType;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public int getApplyTypeNew() {
        return this.applyTypeNew;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public IBaseUser getBaseUser() {
        return this.mUser;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public String getButtonText() {
        return this.buttonText;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public long getChorusGuestStatus() {
        return this.chorusGuestStatus;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public CityEffect getCityEffect() {
        return this.mCityEffect;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public long getClientVersion() {
        return this.clientVersion;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public String getCornerMarkUrl() {
        return this.cornerMarkUrl;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public String getDevicePlatform() {
        return this.devicePlatform;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public IListUserEventInfo getEventInfo() {
        return this.eventInfo;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public long getFanTicket() {
        return this.mFanTicket;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public String getFanTicketDisplayStr() {
        return this.mFanTicketDisplayStr;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public String getFuzzyFanTicket() {
        return this.fuzzyFanTicket;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public String getInteractId() {
        return this.mInteractIdStr;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public int getInteractingState() {
        return this.mInteractingState;
    }

    public int[] getInterestedType() {
        return this.interestedType;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public InviteListUserInfo getInviteListUserInfo() {
        return this.inviteListUserInfo;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public int getInviteeType() {
        return this.inviteeType;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public IBaseUser getInvitor() {
        return this.mInvitor;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public ITeamFightJoinTeamInfo getJoinTeamFightInfo() {
        return this.joinTeamFightInfo;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public long getLastActiveTimeMillis() {
        return this.lastActiveTimeMillis;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public long getLastInvitedTimeMillis() {
        return this.lastInvitedTimeMillis;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public String getLinkMicUniqueIdStr() {
        return this.mLinkmicUniqueIdStr;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public long getLinkRoomId() {
        return this.mLinkRoomId;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public int getLinkStatus() {
        return this.mLinkStatus;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public int getLinkType() {
        return this.mLinkType;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public ILinkedListUserInfo getLinkedListUserInfo() {
        return this.linkedListUserInfo;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public Linkmic2DAvatar getLinkmic2DAvatar() {
        return this.linkmic2DAvatar;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public int getListUserFromType() {
        return this.listUserFromType;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public int getListUserRole() {
        return this.listUserRole;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public int getListUserType() {
        return this.listUserType;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public String getLocation() {
        return this.location;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public long getMFanTicket() {
        return this.mFanTicket;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public String getMInteractIdStr() {
        return this.mInteractIdStr;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public IBaseUser getMInvitor() {
        return this.mInvitor;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public boolean getMIsJoinUser() {
        return this.mIsJoinUser;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public String getMLinkMicUniqueIdStr() {
        return this.mLinkmicUniqueIdStr;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public int getMLinkStatus() {
        return this.mLinkStatus;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public int getMLinkType() {
        return this.mLinkType;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public long getMModifyTime() {
        return this.mModifyTime;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public int getMRoleType() {
        return this.mRoleType;
    }

    public IBaseUser getMUser() {
        return this.mUser;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public IMatchEffect getMatchEffect() {
        return this.mMatchEffect;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public long getMcStatus() {
        return this.mcStatus;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public int getMediaType() {
        return this.mediaType;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public IMicDress getMicDress() {
        return this.micDress;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public IMicPosTagInfo getMicPosTagInfo() {
        return this.micPosTagInfo;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public long getModifyTime() {
        return this.mModifyTime;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public long getModifyTimeInNano() {
        return this.modifyTimeInNano;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public long getOrderedSongCount() {
        return this.orderedSongCount;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public long getOriginLinkType() {
        return this.originLinkType;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public Map.Entry<Long, IRoomLinkerContentBridge> getOtherRoomInfo() {
        return this.otherRoomInfo;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public long getPaidAmount() {
        return this.paidAmount;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public long getPaidCount() {
        return this.paidCount;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public int getPaidMoney() {
        return this.paidMoney;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public int getPositionType() {
        return this.positionType;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public long getRank() {
        return this.rank;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public int getRoleType() {
        return this.mRoleType;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public int getRoomLinkSilenceStatus() {
        return this.mRoomLinkSilenceStatus;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public long getSelfDisciplineDuration() {
        return this.selfDisciplineDuration;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public long getSelfDisciplineDurationTime() {
        return this.selfDisciplineDuration;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public long getSelfDisciplineTargetDuration() {
        return this.selfDisciplineTargetDuration;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public boolean getShowCityEffect() {
        return this.mShowCityEffect;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public int getSilenceStatus() {
        return this.silenceStatus;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public List<KtvMusic> getSongList() {
        return this.songList;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public int getStats() {
        return this.stats;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public ListUserTag getTag() {
        return this.tag;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public List<IListTag> getTags() {
        return this.tags;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public int getTalkState() {
        return this.talkState;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public int getThemedCompetitionRole() {
        return this.themedCompetitionRole;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public IBaseUser getUser() {
        return this.mUser;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public IUserHighScoreSongTag getUserHighScoreSongTag() {
        return this.userHighScoreSongTag;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public int getUserPositionFlex() {
        return this.userPosition;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public long getUserRelationType() {
        return this.userRelationType;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public int getVerifyStatus() {
        return this.verifyStatus;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public IWaitingListUserInfo getWaitingListUserInfo() {
        return this.waitingListUserInfo;
    }

    public int getmApplyType() {
        return this.mApplyType;
    }

    public CityEffect getmCityEffect() {
        return this.mCityEffect;
    }

    public long getmFanTicket() {
        return this.mFanTicket;
    }

    public String getmFanTicketDisplayStr() {
        return this.mFanTicketDisplayStr;
    }

    public String getmInteractIdStr() {
        return this.mInteractIdStr;
    }

    public int getmInteractingState() {
        return this.mInteractingState;
    }

    public IBaseUser getmInvitor() {
        return this.mInvitor;
    }

    public int getmLinkStatus() {
        return this.mLinkStatus;
    }

    public int getmLinkType() {
        return this.mLinkType;
    }

    public MatchEffect getmMatchEffect() {
        return this.mMatchEffect;
    }

    public long getmModifyTime() {
        return this.mModifyTime;
    }

    public int getmRoleType() {
        return this.mRoleType;
    }

    public IBaseUser getmUser() {
        return this.mUser;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public boolean isActive() {
        return this.isActive;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public boolean isAddPrice() {
        return this.isAddPrice;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public boolean isAlreadyInvited() {
        return this.alreadyInvited;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public boolean isAnchorPlayer() {
        return this.isAnchorPlayer;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public boolean isAnonymous() {
        return this.isAnonymous;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public boolean isBackground() {
        return this.isBackground;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public boolean isEnlarged() {
        return this.isEnlarged;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public boolean isHasApplied() {
        return this.isHasApplied;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public boolean isHasExposed() {
        return this.mHasExposed;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public boolean isHasInvited() {
        return this.isHasInvited;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public boolean isHost() {
        return this.isHost;
    }

    public boolean isInWaitingList() {
        return this.isInWaitingList;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public boolean isInviting() {
        return this.isInviting;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public boolean isIsAddPrice() {
        return this.isAddPrice;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public boolean isIsAnonymous() {
        return this.isAnonymous;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public boolean isIsEnlarged() {
        return this.isEnlarged;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public boolean isIsHost() {
        return this.isHost;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public boolean isLinkRoomUser() {
        return this.mIsLinkRoomUser;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public boolean isOpenSendGift() {
        return this.isOpenSendGift;
    }

    public boolean isOutOfDate() {
        return this.outOfDate;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public boolean isSelfBackground() {
        return this.isSelfBackground;
    }

    public boolean ismHasExposed() {
        return this.mHasExposed;
    }

    public boolean ismIsJoinUser() {
        return this.mIsJoinUser;
    }

    public boolean ismIsLinkRoomUser() {
        return this.mIsLinkRoomUser;
    }

    public boolean ismShowCityEffect() {
        return this.mShowCityEffect;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public Long getKSongUid() {
        return Long.valueOf(this.kSongUid);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public boolean isPaidUserLeave() {
        return this.isPaidUserLeave.booleanValue();
    }

    public boolean isTalking() {
        if (this.talkState > 0) {
            return true;
        }
        return false;
    }

    private String getUserId() {
        IBaseUser iBaseUser = this.mUser;
        if (iBaseUser == null) {
            return null;
        }
        return iBaseUser.getUserId();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public int getClientUIPosition() {
        int i = this.clientUIPosition;
        if (i == Integer.MIN_VALUE) {
            return this.userPosition;
        }
        return i;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public long getExpectLeaveTime() {
        LinkedListUserInfo linkedListUserInfo = this.linkedListUserInfo;
        if (linkedListUserInfo != null) {
            return linkedListUserInfo.expectLeaveTime;
        }
        return 0L;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public long getJoinChannelTime() {
        LinkedListUserInfo linkedListUserInfo = this.linkedListUserInfo;
        if (linkedListUserInfo != null) {
            return linkedListUserInfo.joinChannelTime;
        }
        return 0L;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public long getLinkMicPosTagType() {
        MicPosTagInfo micPosTagInfo = this.micPosTagInfo;
        if (micPosTagInfo == null) {
            return 0L;
        }
        return micPosTagInfo.getTagType();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public long getPaidLinkCurrentTime() {
        LinkedListUserInfo linkedListUserInfo = this.linkedListUserInfo;
        if (linkedListUserInfo != null) {
            return linkedListUserInfo.currentTime;
        }
        return 0L;
    }

    public String getRelationship() {
        IBaseUser iBaseUser = this.mUser;
        if (iBaseUser != null) {
            return iBaseUser.getRelationship();
        }
        return "null";
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public int getUserPosition() {
        int i = this.clientUIPosition;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        return this.userPosition;
    }

    public boolean hasSpecialRadioEffect() {
        MicDress micDress = this.micDress;
        if (micDress != null && micDress.voiceWave != null) {
            return true;
        }
        return false;
    }

    public String getTopR() {
        long j = this.rank;
        if (j == 1) {
            return "top1";
        }
        if (j == 2) {
            return "top2";
        }
        if (j == 3) {
            return "top3";
        }
        return "null";
    }

    public boolean isKtvHost() {
        if (this.mcStatus == McStatus.KTV_HOST.ordinal()) {
            return true;
        }
        return false;
    }

    public LinkPlayerInfo() {
        super(ILinkPlayerInfoBridge.class);
        this.mFanTicketDisplayStr = "0";
        this.lastActiveTimeMillis = -1L;
        this.lastInvitedTimeMillis = -1L;
        this.isPaidUserLeave = Boolean.FALSE;
        this.clientUIPosition = Integer.MIN_VALUE;
        this.kSongUid = 0L;
        this.rank = 0L;
        this.mInteractingState = 0;
    }

    public LinkPlayerInfo copy() {
        LinkPlayerInfo linkPlayerInfo = new LinkPlayerInfo();
        linkPlayerInfo.setFanTicket(getFanTicket());
        linkPlayerInfo.mFanTicketDisplayStr = this.mFanTicketDisplayStr;
        linkPlayerInfo.mInteractIdStr = this.mInteractIdStr;
        linkPlayerInfo.mLinkmicUniqueIdStr = this.mLinkmicUniqueIdStr;
        linkPlayerInfo.setUser(getUser());
        linkPlayerInfo.setModifyTime(getModifyTime());
        linkPlayerInfo.setLinkStatus(getLinkStatus());
        linkPlayerInfo.setLinkType(getLinkType());
        linkPlayerInfo.setRoleType(getRoleType());
        linkPlayerInfo.listUserRole = this.listUserRole;
        linkPlayerInfo.paidMoney = this.paidMoney;
        linkPlayerInfo.linkDuration = this.linkDuration;
        linkPlayerInfo.userPosition = this.userPosition;
        linkPlayerInfo.silenceStatus = this.silenceStatus;
        linkPlayerInfo.location = this.location;
        linkPlayerInfo.modifyTimeInNano = this.modifyTimeInNano;
        linkPlayerInfo.talkState = this.talkState;
        linkPlayerInfo.isOpenSendGift = this.isOpenSendGift;
        linkPlayerInfo.isHasInvited = this.isHasInvited;
        linkPlayerInfo.isHasApplied = this.isHasApplied;
        linkPlayerInfo.isHost = this.isHost;
        linkPlayerInfo.mediaType = this.mediaType;
        linkPlayerInfo.cornerMarkUrl = this.cornerMarkUrl;
        linkPlayerInfo.clientVersion = this.clientVersion;
        linkPlayerInfo.appId = this.appId;
        linkPlayerInfo.devicePlatform = this.devicePlatform;
        linkPlayerInfo.mApplyType = this.mApplyType;
        linkPlayerInfo.applyTypeNew = this.applyTypeNew;
        linkPlayerInfo.linkedListUserInfo = this.linkedListUserInfo;
        linkPlayerInfo.isBackground = this.isBackground;
        linkPlayerInfo.isSelfBackground = this.isSelfBackground;
        linkPlayerInfo.mMatchEffect = this.mMatchEffect;
        linkPlayerInfo.mCityEffect = this.mCityEffect;
        linkPlayerInfo.mShowCityEffect = this.mShowCityEffect;
        linkPlayerInfo.mIsJoinUser = this.mIsJoinUser;
        linkPlayerInfo.micDress = this.micDress;
        linkPlayerInfo.isEnlarged = this.isEnlarged;
        linkPlayerInfo.linkmic2DAvatar = this.linkmic2DAvatar;
        linkPlayerInfo.chorusGuestStatus = this.chorusGuestStatus;
        linkPlayerInfo.originLinkType = this.originLinkType;
        linkPlayerInfo.selfDisciplineDuration = this.selfDisciplineDuration;
        linkPlayerInfo.selfDisciplineTargetDuration = this.selfDisciplineTargetDuration;
        linkPlayerInfo.themedCompetitionRole = this.themedCompetitionRole;
        linkPlayerInfo.waitingListUserInfo = this.waitingListUserInfo;
        linkPlayerInfo.rank = this.rank;
        linkPlayerInfo.paidCount = this.paidCount;
        linkPlayerInfo.stats = this.stats;
        linkPlayerInfo.mcStatus = this.mcStatus;
        linkPlayerInfo.mIsLinkRoomUser = this.mIsLinkRoomUser;
        linkPlayerInfo.mLinkRoomId = this.mLinkRoomId;
        linkPlayerInfo.mRoomLinkSilenceStatus = this.mRoomLinkSilenceStatus;
        linkPlayerInfo.isAnonymous = this.isAnonymous;
        linkPlayerInfo.micPosTagInfo = this.micPosTagInfo;
        linkPlayerInfo.userHighScoreSongTag = this.userHighScoreSongTag;
        linkPlayerInfo.isPaidUserLeave = this.isPaidUserLeave;
        return linkPlayerInfo;
    }

    public String toString() {
        String nickName;
        String idString;
        if (getUser() != null) {
            nickName = getUser().getNickName();
            idString = getUser().getIdString();
        } else {
            nickName = "";
            idString = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkPlayerInfo{mInteractIdStr='");
        sb.append(this.mInteractIdStr);
        sb.append('\'');
        sb.append("mLinkmicUniqueIdStr='");
        sb.append(this.mLinkmicUniqueIdStr);
        sb.append('\'');
        sb.append("nickName='");
        sb.append(nickName);
        sb.append("'id=");
        sb.append(idString);
        sb.append("position='");
        sb.append(this.userPosition);
        sb.append("'mediaType='");
        sb.append(this.mediaType);
        sb.append("'mLinkType='");
        sb.append(this.mLinkType);
        sb.append("'isBackground='");
        sb.append(this.isBackground);
        sb.append("'");
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setActive(boolean z) {
        this.isActive = z;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setActiveName(String str) {
        this.activeName = str;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setAddPrice(boolean z) {
        this.isAddPrice = z;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setAddPriceTime(long j) {
        this.addPriceTime = j;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setAiGuestType(int i) {
        this.aiGuestType = i;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setAlreadyInvited(boolean z) {
        this.alreadyInvited = z;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setAnchorPlayer(boolean z) {
        this.isAnchorPlayer = z;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setAnonymous(boolean z) {
        this.isAnonymous = z;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setAppId(long j) {
        this.appId = j;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setApplyType(int i) {
        this.mApplyType = i;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setApplyTypeNew(int i) {
        this.applyTypeNew = i;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setBackground(boolean z) {
        this.isBackground = z;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setButtonText(String str) {
        this.buttonText = str;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setChorusGuestStatus(long j) {
        this.chorusGuestStatus = j;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setClientUIPosition(int i) {
        this.clientUIPosition = i;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setClientVersion(long j) {
        this.clientVersion = j;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setCornerMarkUrl(String str) {
        this.cornerMarkUrl = str;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setDevicePlatform(String str) {
        this.devicePlatform = str;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setEnlarged(boolean z) {
        this.isEnlarged = z;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setFanTicket(long j) {
        this.mFanTicket = j;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setFanTicketDisplayStr(String str) {
        this.mFanTicketDisplayStr = str;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setFuzzyFanTicket(String str) {
        this.fuzzyFanTicket = str;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setHasApplied(boolean z) {
        this.isHasApplied = z;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setHasExposed(boolean z) {
        this.mHasExposed = z;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setHasInvited(boolean z) {
        this.isHasInvited = z;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setHost(boolean z) {
        this.isHost = z;
    }

    public void setInWaitingList(boolean z) {
        this.isInWaitingList = z;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setInteractId(String str) {
        this.mInteractIdStr = str;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setInteractingState(int i) {
        this.mInteractingState = i;
    }

    public void setInterestedType(int[] iArr) {
        this.interestedType = iArr;
    }

    public void setInviteListUserInfo(InviteListUserInfo inviteListUserInfo) {
        this.inviteListUserInfo = inviteListUserInfo;
    }

    public void setInviteeType(int i) {
        this.inviteeType = i;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setInviting(boolean z) {
        this.isInviting = z;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setInvitor(IBaseUser iBaseUser) {
        this.mInvitor = iBaseUser;
    }

    public void setLastActiveTimeMillis(long j) {
        this.lastActiveTimeMillis = j;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setLastInvitedTimeMillis(long j) {
        this.lastInvitedTimeMillis = j;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setLinkDuration(long j) {
        this.linkDuration = (int) j;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setLinkMicUniqueIdStr(String str) {
        this.mLinkmicUniqueIdStr = str;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setLinkRoomId(long j) {
        this.mLinkRoomId = j;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setLinkRoomUser(boolean z) {
        this.mIsLinkRoomUser = z;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setLinkStatus(int i) {
        this.mLinkStatus = i;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setLinkType(int i) {
        this.mLinkType = i;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setLinkmic2DAvatar(Linkmic2DAvatar linkmic2DAvatar) {
        this.linkmic2DAvatar = linkmic2DAvatar;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setListUserFromType(int i) {
        this.listUserFromType = i;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setListUserRole(int i) {
        this.listUserRole = i;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setListUserType(int i) {
        this.listUserType = i;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setLocation(String str) {
        this.location = str;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setMInteractIdStr(String str) {
        this.mInteractIdStr = str;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setMIsJoinUser(boolean z) {
        this.mIsJoinUser = z;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setMLinkMicUniqueIdStr(String str) {
        this.mLinkmicUniqueIdStr = str;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setMcStatus(long j) {
        this.mcStatus = j;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setMediaType(int i) {
        this.mediaType = i;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setModifyTime(long j) {
        this.mModifyTime = j;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setModifyTimeInNano(long j) {
        this.modifyTimeInNano = j;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setOpenSendGift(boolean z) {
        this.isOpenSendGift = z;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setOrderedSongCount(long j) {
        this.orderedSongCount = j;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setOriginLinkType(long j) {
        this.originLinkType = j;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setOtherRoomInfo(Map.Entry<Long, ? extends IRoomLinkerContentBridge> entry) {
        this.otherRoomInfo = entry;
    }

    public void setOutOfDate(boolean z) {
        this.outOfDate = z;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setPaidAmount(long j) {
        this.paidAmount = j;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setPaidCount(long j) {
        this.paidCount = j;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setPaidMoney(int i) {
        this.paidMoney = i;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setPositionType(int i) {
        this.positionType = i;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setRank(long j) {
        this.rank = j;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setRoleType(int i) {
        this.mRoleType = i;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setRoomLinkSilenceStatus(int i) {
        this.mRoomLinkSilenceStatus = i;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setSelfBackground(boolean z) {
        this.isSelfBackground = z;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setSelfDisciplineDuration(long j) {
        this.selfDisciplineDuration = j;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setSelfDisciplineDurationTime(long j) {
        this.selfDisciplineDuration = j;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setSelfDisciplineTargetDuration(long j) {
        this.selfDisciplineTargetDuration = j;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setSelfPreOn(boolean z) {
        this.isSelfPreOn = z;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setShowCityEffect(boolean z) {
        this.mShowCityEffect = z;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setSilenceStatus(int i) {
        this.silenceStatus = i;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setSongList(List<KtvMusic> list) {
        this.songList = list;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setStats(int i) {
        this.stats = i;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setTag(ListUserTag listUserTag) {
        this.tag = listUserTag;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setTags(List<? extends IListTag> list) {
        this.tags = list;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setTalkState(int i) {
        this.talkState = i;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setThemedCompetitionRole(int i) {
        this.themedCompetitionRole = i;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setUser(IBaseUser iBaseUser) {
        this.mUser = iBaseUser;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setUserPosition(int i) {
        this.userPosition = i;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setUserPositionFlex(int i) {
        this.userPosition = i;
    }

    public void setUserRelationType(long j) {
        this.userRelationType = j;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setVerifyStatus(int i) {
        this.verifyStatus = i;
    }

    public void setmApplyType(int i) {
        this.mApplyType = i;
    }

    public void setmCityEffect(CityEffect cityEffect) {
        this.mCityEffect = cityEffect;
    }

    public void setmFanTicket(long j) {
        this.mFanTicket = j;
    }

    public void setmFanTicketDisplayStr(String str) {
        this.mFanTicketDisplayStr = str;
    }

    public void setmHasExposed(boolean z) {
        this.mHasExposed = z;
    }

    public void setmInteractIdStr(String str) {
        this.mInteractIdStr = str;
    }

    public void setmInteractingState(int i) {
        this.mInteractingState = i;
    }

    public void setmInvitor(IBaseUser iBaseUser) {
        this.mInvitor = iBaseUser;
    }

    public void setmIsJoinUser(boolean z) {
        this.mIsJoinUser = z;
    }

    public void setmIsLinkRoomUser(boolean z) {
        this.mIsLinkRoomUser = z;
    }

    public void setmLinkStatus(int i) {
        this.mLinkStatus = i;
    }

    public void setmLinkType(int i) {
        this.mLinkType = i;
    }

    public void setmMatchEffect(MatchEffect matchEffect) {
        this.mMatchEffect = matchEffect;
    }

    public void setmModifyTime(long j) {
        this.mModifyTime = j;
    }

    public void setmRoleType(int i) {
        this.mRoleType = i;
    }

    public void setmShowCityEffect(boolean z) {
        this.mShowCityEffect = z;
    }

    public void setmUser(IBaseUser iBaseUser) {
        this.mUser = iBaseUser;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public boolean isEqual(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        return isEqual((LinkPlayerInfo) iLinkPlayerInfoBridge);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setCityEffect(ICityEffect iCityEffect) {
        this.mCityEffect = (CityEffect) iCityEffect;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setEventInfo(IListUserEventInfo iListUserEventInfo) {
        this.eventInfo = (ListUserEventInfo) iListUserEventInfo;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setJoinTeamFightInfo(ITeamFightJoinTeamInfo iTeamFightJoinTeamInfo) {
        this.joinTeamFightInfo = (TeamFightJoinTeamInfo) iTeamFightJoinTeamInfo;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setKSongUid(Long l) {
        this.kSongUid = l.longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setLinkedListUserInfo(ILinkedListUserInfo iLinkedListUserInfo) {
        this.linkedListUserInfo = (LinkedListUserInfo) iLinkedListUserInfo;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setMatchEffect(IMatchEffect iMatchEffect) {
        this.mMatchEffect = (MatchEffect) iMatchEffect;
    }

    public void setMcStatus(int i) {
        this.mcStatus = i;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setMicDress(IMicDress iMicDress) {
        this.micDress = (MicDress) iMicDress;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setMicPosTagInfo(IMicPosTagInfo iMicPosTagInfo) {
        this.micPosTagInfo = (MicPosTagInfo) iMicPosTagInfo;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setPaidUserLeave(boolean z) {
        this.isPaidUserLeave = Boolean.valueOf(z);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setUserHighScoreSongTag(IUserHighScoreSongTag iUserHighScoreSongTag) {
        this.userHighScoreSongTag = (UserHighScoreSongTag) iUserHighScoreSongTag;
    }

    public void setUserPosition(long j) {
        this.userPosition = (int) j;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void setWaitingListUserInfo(IWaitingListUserInfo iWaitingListUserInfo) {
        this.waitingListUserInfo = (WaitingListUserInfo) iWaitingListUserInfo;
    }

    public boolean isEnlargePlayer(long j) {
        IBaseUser iBaseUser = this.mUser;
        if (iBaseUser != null) {
            return TextUtils.equals(iBaseUser.getIdString(), String.valueOf(j));
        }
        return false;
    }

    public static String getUserNameWithCut(String str) {
        if (str != null) {
            if (str.length() <= 6) {
                return str;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) str.subSequence(0, 5));
            sb.append("...");
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public boolean isSameKtvMusic(List<KtvMusic> list) {
        List<KtvMusic> list2 = this.songList;
        if (list2 == null && list == null) {
            return true;
        }
        if (list2 == null || list == null) {
            return false;
        }
        for (int i = 0; i < this.songList.size(); i++) {
            if (!this.songList.get(i).LJJIJIIJIL(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    public void update(LinkPlayerInfo linkPlayerInfo) {
        if (linkPlayerInfo != null && TextUtils.equals(this.mUser.getIdString(), linkPlayerInfo.mUser.getIdString())) {
            this.mFanTicket = linkPlayerInfo.mFanTicket;
            this.mFanTicketDisplayStr = linkPlayerInfo.mFanTicketDisplayStr;
            this.mUser = linkPlayerInfo.mUser;
            long j = linkPlayerInfo.mModifyTime;
            if (j > this.mModifyTime) {
                this.mModifyTime = j;
            }
            this.mLinkStatus = linkPlayerInfo.mLinkStatus;
            this.mLinkType = linkPlayerInfo.mLinkType;
            this.mRoleType = linkPlayerInfo.mRoleType;
            this.listUserRole = linkPlayerInfo.listUserRole;
            this.paidMoney = linkPlayerInfo.paidMoney;
            this.paidCount = linkPlayerInfo.paidCount;
            this.linkedListUserInfo = linkPlayerInfo.linkedListUserInfo;
            this.micDress = linkPlayerInfo.micDress;
            this.isEnlarged = linkPlayerInfo.isEnlarged;
            this.linkmic2DAvatar = linkPlayerInfo.linkmic2DAvatar;
            this.chorusGuestStatus = linkPlayerInfo.chorusGuestStatus;
            this.selfDisciplineDuration = linkPlayerInfo.selfDisciplineDuration;
            this.selfDisciplineTargetDuration = linkPlayerInfo.selfDisciplineTargetDuration;
            this.themedCompetitionRole = linkPlayerInfo.themedCompetitionRole;
            this.waitingListUserInfo = linkPlayerInfo.waitingListUserInfo;
            this.rank = linkPlayerInfo.rank;
            this.silenceStatus = linkPlayerInfo.silenceStatus;
            this.mIsLinkRoomUser = linkPlayerInfo.mIsLinkRoomUser;
            this.mLinkRoomId = linkPlayerInfo.mLinkRoomId;
            this.mRoomLinkSilenceStatus = linkPlayerInfo.mRoomLinkSilenceStatus;
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge
    public void update(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        LinkPlayerInfo linkPlayerInfo;
        if ((iLinkPlayerInfoBridge instanceof LinkPlayerInfo) && (linkPlayerInfo = (LinkPlayerInfo) iLinkPlayerInfoBridge) != null && TextUtils.equals(this.mUser.getIdString(), linkPlayerInfo.mUser.getIdString())) {
            this.mFanTicket = linkPlayerInfo.mFanTicket;
            this.mFanTicketDisplayStr = linkPlayerInfo.mFanTicketDisplayStr;
            this.mUser = linkPlayerInfo.mUser;
            long j = linkPlayerInfo.mModifyTime;
            if (j > this.mModifyTime) {
                this.mModifyTime = j;
            }
            this.mLinkStatus = linkPlayerInfo.mLinkStatus;
            this.mLinkType = linkPlayerInfo.mLinkType;
            this.mRoleType = linkPlayerInfo.mRoleType;
            this.listUserRole = linkPlayerInfo.listUserRole;
            this.paidMoney = linkPlayerInfo.paidMoney;
            this.paidCount = linkPlayerInfo.paidCount;
            this.linkedListUserInfo = linkPlayerInfo.linkedListUserInfo;
            this.micDress = linkPlayerInfo.micDress;
            this.isEnlarged = linkPlayerInfo.isEnlarged;
            this.linkmic2DAvatar = linkPlayerInfo.linkmic2DAvatar;
            this.chorusGuestStatus = linkPlayerInfo.chorusGuestStatus;
            this.selfDisciplineDuration = linkPlayerInfo.selfDisciplineDuration;
            this.selfDisciplineTargetDuration = linkPlayerInfo.selfDisciplineTargetDuration;
            this.themedCompetitionRole = linkPlayerInfo.themedCompetitionRole;
            this.waitingListUserInfo = linkPlayerInfo.waitingListUserInfo;
            this.rank = linkPlayerInfo.rank;
            this.silenceStatus = linkPlayerInfo.silenceStatus;
            this.mIsLinkRoomUser = linkPlayerInfo.mIsLinkRoomUser;
            this.mLinkRoomId = linkPlayerInfo.mLinkRoomId;
            this.mRoomLinkSilenceStatus = linkPlayerInfo.mRoomLinkSilenceStatus;
        }
    }

    public boolean isEqual(LinkPlayerInfo linkPlayerInfo) {
        IBaseUser iBaseUser;
        IBaseUser iBaseUser2;
        if (linkPlayerInfo == null) {
            return false;
        }
        if (this == linkPlayerInfo) {
            return true;
        }
        if (this.mFanTicket == linkPlayerInfo.mFanTicket && TextUtils.equals(this.mFanTicketDisplayStr, linkPlayerInfo.mFanTicketDisplayStr) && (iBaseUser = this.mUser) != null && iBaseUser.equals(linkPlayerInfo.mUser) && ((iBaseUser2 = this.mInvitor) != null ? iBaseUser2.equals(linkPlayerInfo.mInvitor) : linkPlayerInfo.mInvitor == null) && this.mModifyTime == linkPlayerInfo.mModifyTime && this.mLinkStatus == linkPlayerInfo.mLinkStatus && this.mLinkType == linkPlayerInfo.mLinkType && this.mRoleType == linkPlayerInfo.mRoleType && this.paidMoney == linkPlayerInfo.paidMoney && this.linkDuration == linkPlayerInfo.linkDuration && this.userPosition == linkPlayerInfo.userPosition && this.silenceStatus == linkPlayerInfo.silenceStatus && TextUtils.equals(this.mInteractIdStr, linkPlayerInfo.mInteractIdStr) && TextUtils.equals(this.mLinkmicUniqueIdStr, linkPlayerInfo.mLinkmicUniqueIdStr) && TextUtils.equals(this.location, linkPlayerInfo.location) && this.userRelationType == linkPlayerInfo.userRelationType && this.modifyTimeInNano == linkPlayerInfo.modifyTimeInNano && this.isHost == linkPlayerInfo.isHost) {
            if (this.songList == null) {
                if (linkPlayerInfo.songList != null) {
                    return false;
                }
            } else if (isSameKtvMusic(linkPlayerInfo.songList)) {
            }
            if (this.orderedSongCount == linkPlayerInfo.orderedSongCount && this.isActive == linkPlayerInfo.isActive && this.lastActiveTimeMillis == linkPlayerInfo.lastActiveTimeMillis && this.lastInvitedTimeMillis == linkPlayerInfo.lastInvitedTimeMillis && this.isAddPrice == linkPlayerInfo.isAddPrice && this.addPriceTime == linkPlayerInfo.addPriceTime) {
                TeamFightJoinTeamInfo teamFightJoinTeamInfo = this.joinTeamFightInfo;
                if (teamFightJoinTeamInfo == null) {
                    if (linkPlayerInfo.joinTeamFightInfo != null) {
                        return false;
                    }
                } else if (teamFightJoinTeamInfo.equals(linkPlayerInfo.joinTeamFightInfo)) {
                }
                if (this.listUserType == linkPlayerInfo.listUserType && this.listUserFromType == linkPlayerInfo.listUserFromType) {
                    WaitingListUserInfo waitingListUserInfo = this.waitingListUserInfo;
                    if (waitingListUserInfo == null) {
                        if (linkPlayerInfo.waitingListUserInfo != null) {
                            return false;
                        }
                    } else if (waitingListUserInfo.equals(linkPlayerInfo.waitingListUserInfo)) {
                    }
                    if (this.mcStatus == linkPlayerInfo.mcStatus) {
                        InviteListUserInfo inviteListUserInfo = this.inviteListUserInfo;
                        if (inviteListUserInfo == null) {
                            if (linkPlayerInfo.inviteListUserInfo != null) {
                                return false;
                            }
                        } else if (inviteListUserInfo.equals(linkPlayerInfo.inviteListUserInfo)) {
                        }
                        LinkedListUserInfo linkedListUserInfo = this.linkedListUserInfo;
                        if (linkedListUserInfo == null) {
                            if (linkPlayerInfo.linkedListUserInfo != null) {
                                return false;
                            }
                        } else if (linkedListUserInfo.same(linkPlayerInfo.linkedListUserInfo)) {
                        }
                        if (this.listUserRole == linkPlayerInfo.listUserRole && TextUtils.equals(this.fuzzyFanTicket, linkPlayerInfo.fuzzyFanTicket)) {
                            MicPosTagInfo micPosTagInfo = this.micPosTagInfo;
                            if (micPosTagInfo == null) {
                                if (linkPlayerInfo.micPosTagInfo != null) {
                                    return false;
                                }
                            } else if (micPosTagInfo.equals(linkPlayerInfo.micPosTagInfo)) {
                            }
                            if (this.isSelfPreOn == linkPlayerInfo.isSelfPreOn) {
                                MicDress micDress = this.micDress;
                                if (micDress == null) {
                                    if (linkPlayerInfo.micDress != null) {
                                        return false;
                                    }
                                } else if (micDress.isEqual(linkPlayerInfo.micDress)) {
                                }
                                if (this.paidCount == linkPlayerInfo.paidCount && this.selfDisciplineDuration == linkPlayerInfo.selfDisciplineDuration && this.selfDisciplineTargetDuration == linkPlayerInfo.selfDisciplineTargetDuration && this.isPaidUserLeave == linkPlayerInfo.isPaidUserLeave && this.paidAmount == linkPlayerInfo.paidAmount && this.isBackground == linkPlayerInfo.isBackground && this.isSelfBackground == linkPlayerInfo.isSelfBackground && this.isEnlarged == linkPlayerInfo.isEnlarged && this.isAnonymous == linkPlayerInfo.isAnonymous && this.talkState == linkPlayerInfo.talkState && this.mediaType == linkPlayerInfo.mediaType && this.stats == linkPlayerInfo.stats && TextUtils.equals(this.activeName, linkPlayerInfo.activeName) && this.verifyStatus == linkPlayerInfo.verifyStatus && this.isInviting == linkPlayerInfo.isInviting && this.isOpenSendGift == linkPlayerInfo.isOpenSendGift && this.isHasInvited == linkPlayerInfo.isHasInvited && this.isHasApplied == linkPlayerInfo.isHasApplied && this.mApplyType == linkPlayerInfo.mApplyType && this.applyTypeNew == linkPlayerInfo.applyTypeNew) {
                                    MatchEffect matchEffect = this.mMatchEffect;
                                    if (matchEffect == null) {
                                        if (linkPlayerInfo.mMatchEffect != null) {
                                            return false;
                                        }
                                    } else if (matchEffect.equals(linkPlayerInfo.mMatchEffect)) {
                                    }
                                    CityEffect cityEffect = this.mCityEffect;
                                    if (cityEffect == null) {
                                        if (linkPlayerInfo.mCityEffect != null) {
                                            return false;
                                        }
                                    } else if (cityEffect.equals(linkPlayerInfo.mCityEffect)) {
                                    }
                                    if (this.mShowCityEffect == linkPlayerInfo.mShowCityEffect && this.mIsJoinUser == linkPlayerInfo.mIsJoinUser && this.mHasExposed == linkPlayerInfo.mHasExposed && this.mIsLinkRoomUser == linkPlayerInfo.mIsLinkRoomUser && this.mLinkRoomId == linkPlayerInfo.mLinkRoomId && this.mRoomLinkSilenceStatus == linkPlayerInfo.mRoomLinkSilenceStatus && this.clientVersion == linkPlayerInfo.clientVersion && this.appId == linkPlayerInfo.appId && TextUtils.equals(this.devicePlatform, linkPlayerInfo.devicePlatform) && this.rank == linkPlayerInfo.rank) {
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public void updateByLinkUser(IAnchorLinkUserBridge iAnchorLinkUserBridge, ListUserExtra listUserExtra) {
        boolean z;
        this.mUser = iAnchorLinkUserBridge.getUser();
        this.mInteractIdStr = iAnchorLinkUserBridge.getLinkMicIdStr();
        this.mLinkStatus = iAnchorLinkUserBridge.getStatus();
        this.userPosition = iAnchorLinkUserBridge.getUserPosition();
        this.silenceStatus = iAnchorLinkUserBridge.getSilenceStatus();
        this.mModifyTime = iAnchorLinkUserBridge.getModifyTime();
        this.mRoleType = iAnchorLinkUserBridge.getRoleType();
        this.mLinkType = iAnchorLinkUserBridge.getLinkType();
        this.mediaType = iAnchorLinkUserBridge.getApplyType();
        boolean z2 = true;
        if (iAnchorLinkUserBridge.isBackground() == 1) {
            z = true;
        } else {
            z = false;
        }
        this.isBackground = z;
        if (iAnchorLinkUserBridge.getContent() != null && iAnchorLinkUserBridge.getContent().getLinkMicAudienceContent() != null) {
            this.linkmic2DAvatar = iAnchorLinkUserBridge.getContent().getLinkMicAudienceContent().getLinkmic2DAvatar();
        }
        if (iAnchorLinkUserBridge.getContent() == null || iAnchorLinkUserBridge.getContent().getLinkMicAudienceContent() == null || !iAnchorLinkUserBridge.getContent().getLinkMicAudienceContent().isEnlarged()) {
            z2 = false;
        }
        this.isEnlarged = z2;
        if (iAnchorLinkUserBridge.getContent() != null && iAnchorLinkUserBridge.getContent().getLinkMicAudienceContent() != null) {
            this.selfDisciplineDuration = iAnchorLinkUserBridge.getContent().getLinkMicAudienceContent().getSelfDisciplineDurationTime();
            this.selfDisciplineTargetDuration = iAnchorLinkUserBridge.getContent().getLinkMicAudienceContent().getSelfDisciplineDurationTime();
            this.themedCompetitionRole = iAnchorLinkUserBridge.getContent().getLinkMicAudienceContent().getThemedCompetitionRole();
            this.chorusGuestStatus = iAnchorLinkUserBridge.getContent().getLinkMicAudienceContent().getChorusGuestStatus();
        }
        if (listUserExtra != null) {
            this.mFanTicket = listUserExtra.fanTicket;
            this.listUserRole = listUserExtra.listUserRole;
            this.linkedListUserInfo = LinkedListUserInfo.copy(listUserExtra.joinChannelTime, listUserExtra.expectLeaveTime, listUserExtra.currentTime);
        }
    }
}
