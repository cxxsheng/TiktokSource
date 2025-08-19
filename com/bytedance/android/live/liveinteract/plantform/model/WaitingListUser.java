package com.bytedance.android.live.liveinteract.plantform.model;

import X.C07WH;
import X.C0A2Z;
import X.C0AJ4;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.message.model.IUserHighScoreSongTag;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.UserHighScoreSongTag;
import com.bytedance.android.livesdk.message.model.UserHighScoreSongTag__ProtoDecoder;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class WaitingListUser extends FlexModelBase<IWaitingListUser> implements IWaitingListUser, InterfaceC2508409lX, C07WH {
    public static final C0AJ4 Companion = new C0AJ4();
    public static final InterfaceC21248117ym<WaitingListUser> META;
    public static final InterfaceC21252217zR meta_add_price_time_ms;
    public static final InterfaceC21252217zR meta_already_invited;
    public static final InterfaceC21252217zR meta_app_id;
    public static final InterfaceC21252217zR meta_application_has_expired;
    public static final InterfaceC21252217zR meta_application_reason;
    public static final InterfaceC21252217zR meta_apply_type;
    public static final InterfaceC21252217zR meta_button_text;
    public static final InterfaceC21252217zR meta_client_version;
    public static final InterfaceC21252217zR meta_device_platform;
    public static final InterfaceC21252217zR meta_event_info;
    public static final InterfaceC21252217zR meta_fan_ticket;
    public static final InterfaceC21252217zR meta_high_score_song_tag;
    public static final InterfaceC21252217zR meta_invitor;
    public static final InterfaceC21252217zR meta_is_active;
    public static final InterfaceC21252217zR meta_is_add_price;
    public static final InterfaceC21252217zR meta_is_anonymous;
    public static final InterfaceC21252217zR meta_is_mutual_following;
    public static final InterfaceC21252217zR meta_join_teamfight_info;
    public static final InterfaceC21252217zR meta_last_7_days_gift_count_text;
    public static final InterfaceC21252217zR meta_link_status;
    public static final InterfaceC21252217zR meta_link_type;
    public static final InterfaceC21252217zR meta_linkmic_id;
    public static final InterfaceC21252217zR meta_linkmic_id_str;
    public static final InterfaceC21252217zR meta_list_user_from_type;
    public static final InterfaceC21252217zR meta_list_user_type;
    public static final InterfaceC21252217zR meta_mic_pos_tag_info;
    public static final InterfaceC21252217zR meta_modify_time;
    public static final InterfaceC21252217zR meta_offset;
    public static final InterfaceC21252217zR meta_order_song_count;
    public static final InterfaceC21252217zR meta_paid_amount;
    public static final InterfaceC21252217zR meta_rank;
    public static final InterfaceC21252217zR meta_role_type;
    public static final InterfaceC21252217zR meta_silence_status;
    public static final InterfaceC21252217zR meta_song_list;
    public static final InterfaceC21252217zR meta_tag;
    public static final InterfaceC21252217zR meta_tags;
    public static final InterfaceC21252217zR meta_user;
    public static final InterfaceC21252217zR meta_user_position;

    @SerializedName("add_price_time_ms")
    public long addPriceTime;

    @IgnoreProtoFieldCheck
    @SerializedName("already_invited")
    public boolean alreadyInvited;

    @SerializedName(Constants.APP_ID)
    public long appId;

    @SerializedName("application_reason")
    public String applyReason;

    @SerializedName("apply_type")
    public int applyType;

    @SerializedName("button_text")
    public String buttonText;

    @SerializedName("client_version")
    public long clientVersion;

    @SerializedName("device_platform")
    public String devicePlatform;

    @SerializedName("event_info")
    public IListUserEventInfo eventInfo;
    public NullableCachedModelProperty<IListUserEventInfo> eventInfoDelegate;

    @SerializedName("fan_ticket")
    public String fanTicket;

    @SerializedName("application_has_expired")
    public boolean hasExpired;

    @SerializedName("invitor")
    public IBaseUser invitor;
    public NullableCachedModelProperty<IBaseUser> invitorDelegate;

    @SerializedName("is_active")
    public boolean isActive;

    @SerializedName("is_add_price")
    public boolean isAddPrice;

    @SerializedName("is_anonymous")
    public boolean isAnonymous;
    public transient boolean isHasApplied;

    @SerializedName("is_mutual_following")
    public boolean isMutualFollow;

    @SerializedName("join_teamfight_info")
    public TeamFightJoinTeamInfo joinTeamFightInfo;
    public NullableCachedModelProperty<TeamFightJoinTeamInfo> joinTeamFightInfoDelegate;

    @SerializedName("last_7_days_gift_count_text")
    public String last7DaysGiftCountTxt;

    @SerializedName("linkmic_id")
    public long linkmicId;

    @SerializedName("linkmic_id_str")
    public String linkmicIdStr;

    @SerializedName("list_user_from_type")
    public int listUserFromType;

    @SerializedName("list_user_type")
    public int listUserType;

    @SerializedName("link_status")
    public int mLinkStatus;

    @SerializedName("link_type")
    public int mLinkType;

    @SerializedName("role_type")
    public int mRoleType;

    @SerializedName("mic_pos_tag_info")
    public MicPosTagInfo micPosTag;
    public NullableCachedModelProperty<MicPosTagInfo> micPosTagDelegate;

    @SerializedName("modify_time")
    public long modifyTime;

    @SerializedName("offset")
    public long offset;

    @SerializedName("order_song_count")
    public long orderedSongCount;

    @SerializedName("paid_amount")
    public long paidAmount;

    @SerializedName("rank")
    public long rank;

    @SerializedName("silence_status")
    public int silenceStatus;

    @SerializedName("song_list")
    public List<KtvMusic> songList;

    @SerializedName("tag")
    public ListUserTag tag;
    public NullableCachedModelProperty<ListUserTag> tagDelegate;

    @SerializedName("tags")
    public List<? extends IListTag> tags;

    @SerializedName("user")
    public IBaseUser user;
    public NullableCachedModelProperty<IBaseUser> userDelegate;

    @SerializedName("high_score_song_tag")
    public UserHighScoreSongTag userHighScoreSongTag;
    public NullableCachedModelProperty<UserHighScoreSongTag> userHighScoreSongTagDelegate;

    @SerializedName("user_position")
    public int userPosition;

    public static final Type meta_event_info$_anonymous_$6() {
        return C21247217yd.LIZJ(IListUserEventInfo.class);
    }

    public static final Type meta_invitor$_anonymous_$2() {
        return C21247217yd.LIZJ(IBaseUser.class);
    }

    public static final Type meta_tags$_anonymous_$5() {
        return C21247217yd.LIZJ(IListTag.class);
    }

    public static final Type meta_user$_anonymous_() {
        return C21247217yd.LIZJ(IBaseUser.class);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public long getAddPriceTime() {
        return ((Long) getDataNode().get(meta_add_price_time_ms, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public boolean getAlreadyInvited() {
        return ((Boolean) getDataNode().get(meta_already_invited, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public long getAppId() {
        return ((Long) getDataNode().get(meta_app_id, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public String getApplyReason() {
        return (String) getDataNode().get(meta_application_reason, null);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public int getApplyType() {
        return ((Integer) getDataNode().get(meta_apply_type, 0)).intValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public String getButtonText() {
        return (String) getDataNode().get(meta_button_text, "");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public long getClientVersion() {
        return ((Long) getDataNode().get(meta_client_version, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public String getDevicePlatform() {
        return (String) getDataNode().get(meta_device_platform, "");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public IListUserEventInfo getEventInfo() {
        return this.eventInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public String getFanTicket() {
        return (String) getDataNode().get(meta_fan_ticket, null);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public boolean getHasExpired() {
        return ((Boolean) getDataNode().get(meta_application_has_expired, Boolean.FALSE)).booleanValue();
    }

    public final IBaseUser getInvitor() {
        return this.invitorDelegate.getValue();
    }

    public final TeamFightJoinTeamInfo getJoinTeamFightInfo() {
        return this.joinTeamFightInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public String getLast7DaysGiftCountTxt() {
        return (String) getDataNode().get(meta_last_7_days_gift_count_text, null);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public long getLinkmicId() {
        return ((Long) getDataNode().get(meta_linkmic_id, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public String getLinkmicIdStr() {
        return (String) getDataNode().get(meta_linkmic_id_str, "");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public int getListUserFromType() {
        return ((Integer) getDataNode().get(meta_list_user_from_type, 0)).intValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public int getListUserType() {
        return ((Integer) getDataNode().get(meta_list_user_type, 0)).intValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public int getMLinkStatus() {
        return ((Integer) getDataNode().get(meta_link_status, 0)).intValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public int getMLinkType() {
        return ((Integer) getDataNode().get(meta_link_type, 0)).intValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public int getMRoleType() {
        return ((Integer) getDataNode().get(meta_role_type, 0)).intValue();
    }

    public final MicPosTagInfo getMicPosTag() {
        return this.micPosTagDelegate.getValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public long getModifyTime() {
        return ((Long) getDataNode().get(meta_modify_time, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public long getOffset() {
        return ((Long) getDataNode().get(meta_offset, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public long getOrderedSongCount() {
        return ((Long) getDataNode().get(meta_order_song_count, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public long getPaidAmount() {
        return ((Long) getDataNode().get(meta_paid_amount, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public long getRank() {
        return ((Long) getDataNode().get(meta_rank, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public int getSilenceStatus() {
        return ((Integer) getDataNode().get(meta_silence_status, 0)).intValue();
    }

    public final List<KtvMusic> getSongList() {
        return (List) getDataNode().get(meta_song_list, new ArrayList());
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public ListUserTag getTag() {
        return this.tagDelegate.getValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public List<IListTag> getTags() {
        return (List) getDataNode().get(meta_tags, new ArrayList());
    }

    public final IBaseUser getUser() {
        return this.userDelegate.getValue();
    }

    public final UserHighScoreSongTag getUserHighScoreSongTag() {
        return this.userHighScoreSongTagDelegate.getValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public int getUserPosition() {
        Long l = (Long) getDataNode().get(meta_user_position, 0L);
        return (l == null ? null : Integer.valueOf(l.intValue())).intValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public boolean isActive() {
        return ((Boolean) getDataNode().get(meta_is_active, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public boolean isAddPrice() {
        return ((Boolean) getDataNode().get(meta_is_add_price, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public boolean isAnonymous() {
        return ((Boolean) getDataNode().get(meta_is_anonymous, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public boolean isMutualFollow() {
        return ((Boolean) getDataNode().get(meta_is_mutual_following, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setActive(boolean z) {
        getDataNode().set(meta_is_active, Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setAddPrice(boolean z) {
        getDataNode().set(meta_is_add_price, Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setAddPriceTime(long j) {
        getDataNode().set(meta_add_price_time_ms, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setAlreadyInvited(boolean z) {
        getDataNode().set(meta_already_invited, Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setAnonymous(boolean z) {
        getDataNode().set(meta_is_anonymous, Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setAppId(long j) {
        getDataNode().set(meta_app_id, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setApplyReason(String str) {
        getDataNode().set(meta_application_reason, str);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setApplyType(int i) {
        getDataNode().set(meta_apply_type, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setButtonText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_button_text, str);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setClientVersion(long j) {
        getDataNode().set(meta_client_version, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setDevicePlatform(String str) {
        getDataNode().set(meta_device_platform, str);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setEventInfo(IListUserEventInfo iListUserEventInfo) {
        this.eventInfoDelegate.setValue(iListUserEventInfo);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setFanTicket(String str) {
        getDataNode().set(meta_fan_ticket, str);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setHasExpired(boolean z) {
        getDataNode().set(meta_application_has_expired, Boolean.valueOf(z));
    }

    public final void setInvitor(IBaseUser iBaseUser) {
        this.invitorDelegate.setValue(iBaseUser);
    }

    public final void setJoinTeamFightInfo(TeamFightJoinTeamInfo teamFightJoinTeamInfo) {
        this.joinTeamFightInfoDelegate.setValue(teamFightJoinTeamInfo);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setLast7DaysGiftCountTxt(String str) {
        getDataNode().set(meta_last_7_days_gift_count_text, str);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setLinkmicId(long j) {
        getDataNode().set(meta_linkmic_id, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setLinkmicIdStr(String str) {
        getDataNode().set(meta_linkmic_id_str, str);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setListUserFromType(int i) {
        getDataNode().set(meta_list_user_from_type, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setListUserType(int i) {
        getDataNode().set(meta_list_user_type, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setMLinkStatus(int i) {
        getDataNode().set(meta_link_status, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setMLinkType(int i) {
        getDataNode().set(meta_link_type, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setMRoleType(int i) {
        getDataNode().set(meta_role_type, Integer.valueOf(i));
    }

    public final void setMicPosTag(MicPosTagInfo micPosTagInfo) {
        this.micPosTagDelegate.setValue(micPosTagInfo);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setModifyTime(long j) {
        getDataNode().set(meta_modify_time, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setMutualFollow(boolean z) {
        getDataNode().set(meta_is_mutual_following, Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setOffset(long j) {
        getDataNode().set(meta_offset, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setOrderedSongCount(long j) {
        getDataNode().set(meta_order_song_count, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setPaidAmount(long j) {
        getDataNode().set(meta_paid_amount, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setRank(long j) {
        getDataNode().set(meta_rank, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setSilenceStatus(int i) {
        getDataNode().set(meta_silence_status, Integer.valueOf(i));
    }

    public final void setSongList(List<KtvMusic> list) {
        getDataNode().set(meta_song_list, list);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setTag(ListUserTag listUserTag) {
        this.tagDelegate.setValue(listUserTag);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setTags(List<? extends IListTag> list) {
        getDataNode().set(meta_tags, list);
    }

    public final void setUser(IBaseUser iBaseUser) {
        this.userDelegate.setValue(iBaseUser);
    }

    public final void setUserHighScoreSongTag(UserHighScoreSongTag userHighScoreSongTag) {
        this.userHighScoreSongTagDelegate.setValue(userHighScoreSongTag);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setUserPosition(int i) {
        getDataNode().set(meta_user_position, Long.valueOf(i));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public boolean isHasApplied() {
        return this.isHasApplied;
    }

    public static final Type meta_high_score_song_tag$_anonymous_$4() {
        UserHighScoreSongTag__ProtoDecoder.Companion.getClass();
        return UserHighScoreSongTag__ProtoDecoder.META;
    }

    public static final Type meta_join_teamfight_info$_anonymous_$3() {
        TeamFightJoinTeamInfo__ProtoDecoder.Companion.getClass();
        return TeamFightJoinTeamInfo__ProtoDecoder.META;
    }

    public static final Type meta_mic_pos_tag_info$_anonymous_$1() {
        MicPosTagInfo.Companion.getClass();
        return MicPosTagInfo.META;
    }

    public static final Type meta_song_list$_anonymous_$0() {
        KtvMusic.I.getClass();
        return KtvMusic.f6879J;
    }

    public static final Type meta_tag$_anonymous_$7() {
        ListUserTag.Companion.getClass();
        return ListUserTag.META;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public IListUserEventInfo getEventInfoFlex() {
        return getEventInfo();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public IBaseUser getInvitorFlex() {
        return getInvitor();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public ITeamFightJoinTeamInfo getJoinTeamFightInfoFlex() {
        return getJoinTeamFightInfo();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public IMicPosTagInfo getMicPosTagFlex() {
        return getMicPosTag();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public List<KtvMusic> getSongListFlex() {
        return getSongList();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public IBaseUser getUserFlex() {
        return getUser();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public IUserHighScoreSongTag getUserHighScoreSongTagFlex() {
        return getUserHighScoreSongTag();
    }

    public WaitingListUser() {
        super(IWaitingListUser.class);
        this.userDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_user, null);
        this.micPosTagDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_mic_pos_tag_info, null);
        this.invitorDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_invitor, null);
        this.joinTeamFightInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_join_teamfight_info, null);
        this.userHighScoreSongTagDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_high_score_song_tag, null);
        this.eventInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_event_info, null);
        this.tagDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_tag, null);
    }

    public int hashCode() {
        int i;
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i2;
        int i3;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        int i4;
        int iHashCode8;
        int iHashCode9;
        int i5 = 1231;
        if (isHasApplied()) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i6 = i * 37;
        IBaseUser user = getUser();
        int iHashCode10 = 0;
        if (user != null) {
            iHashCode = user.hashCode();
        } else {
            iHashCode = 0;
        }
        long linkmicId = getLinkmicId();
        int i7 = (((i6 + iHashCode) * 37) + ((int) (linkmicId ^ (linkmicId >>> 32)))) * 37;
        long modifyTime = getModifyTime();
        int mLinkStatus = (((((((((((i7 + ((int) (modifyTime ^ (modifyTime >>> 32)))) * 37) + getMLinkStatus()) * 37) + getMLinkType()) * 37) + getMRoleType()) * 37) + getUserPosition()) * 37) + getSilenceStatus()) * 37;
        String linkmicIdStr = getLinkmicIdStr();
        if (linkmicIdStr != null) {
            iHashCode2 = linkmicIdStr.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i8 = (mLinkStatus + iHashCode2) * 37;
        List<KtvMusic> songList = getSongList();
        if (songList != null) {
            iHashCode3 = songList.hashCode();
        } else {
            iHashCode3 = 0;
        }
        long appId = getAppId();
        int i9 = (((i8 + iHashCode3) * 37) + ((int) (appId ^ (appId >>> 32)))) * 37;
        long clientVersion = getClientVersion();
        int i10 = (i9 + ((int) (clientVersion ^ (clientVersion >>> 32)))) * 37;
        String devicePlatform = getDevicePlatform();
        if (devicePlatform != null) {
            iHashCode4 = devicePlatform.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int listUserType = (((((i10 + iHashCode4) * 37) + getListUserType()) * 37) + getListUserFromType()) * 37;
        if (getHasExpired()) {
            i2 = 1231;
        } else {
            i2 = 1237;
        }
        int i11 = (listUserType + i2) * 37;
        if (isMutualFollow()) {
            i3 = 1231;
        } else {
            i3 = 1237;
        }
        int i12 = (i11 + i3) * 37;
        String applyReason = getApplyReason();
        if (applyReason != null) {
            iHashCode5 = applyReason.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i13 = (i12 + iHashCode5) * 37;
        String last7DaysGiftCountTxt = getLast7DaysGiftCountTxt();
        if (last7DaysGiftCountTxt != null) {
            iHashCode6 = last7DaysGiftCountTxt.hashCode();
        } else {
            iHashCode6 = 0;
        }
        int i14 = (i13 + iHashCode6) * 37;
        String fanTicket = getFanTicket();
        if (fanTicket != null) {
            iHashCode7 = fanTicket.hashCode();
        } else {
            iHashCode7 = 0;
        }
        long offset = getOffset();
        int i15 = (((i14 + iHashCode7) * 37) + ((int) (offset ^ (offset >>> 32)))) * 37;
        long rank = getRank();
        int i16 = (i15 + ((int) (rank ^ (rank >>> 32)))) * 37;
        if (isAddPrice()) {
            i4 = 1231;
        } else {
            i4 = 1237;
        }
        long addPriceTime = getAddPriceTime();
        int i17 = (((i16 + i4) * 37) + ((int) (addPriceTime ^ (addPriceTime >>> 32)))) * 37;
        if (!isAnonymous()) {
            i5 = 1237;
        }
        int i18 = (i17 + i5) * 37;
        MicPosTagInfo micPosTag = getMicPosTag();
        if (micPosTag != null) {
            iHashCode8 = micPosTag.hashCode();
        } else {
            iHashCode8 = 0;
        }
        int i19 = (i18 + iHashCode8) * 37;
        IBaseUser invitor = getInvitor();
        if (invitor != null) {
            iHashCode9 = invitor.hashCode();
        } else {
            iHashCode9 = 0;
        }
        int applyType = (((i19 + iHashCode9) * 37) + getApplyType()) * 37;
        TeamFightJoinTeamInfo joinTeamFightInfo = getJoinTeamFightInfo();
        if (joinTeamFightInfo != null) {
            iHashCode10 = joinTeamFightInfo.hashCode();
        }
        return applyType + iHashCode10;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("user", 1, new C21247617yh("webcast.data.User"), new AObjectS15S0000000_5(91));
        meta_user = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("linkmic_id", 2, c0a2z, null);
        meta_linkmic_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("modify_time", 3, c0a2z, null);
        meta_modify_time = c21247917yk3;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("link_status", 4, c260330A2a, null);
        meta_link_status = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("link_type", 5, c260330A2a, null);
        meta_link_type = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("role_type", 6, c260330A2a, null);
        meta_role_type = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("user_position", 7, c0a2z, null);
        meta_user_position = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("silence_status", 8, c260330A2a, null);
        meta_silence_status = c21247917yk8;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk9 = new C21247917yk("linkmic_id_str", 9, c260390A2g, null);
        meta_linkmic_id_str = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("song_list", 10, new C1607280rop(new C21247617yh("webcast.data.KtvSongStruct")), new AObjectS15S0000000_5(40));
        meta_song_list = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk(Constants.APP_ID, 11, c0a2z, null);
        meta_app_id = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("client_version", 12, c0a2z, null);
        meta_client_version = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("device_platform", 13, c260390A2g, null);
        meta_device_platform = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("list_user_type", 14, c260330A2a, null);
        meta_list_user_type = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("list_user_from_type", 15, c260330A2a, null);
        meta_list_user_from_type = c21247917yk15;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk16 = new C21247917yk("application_has_expired", 16, c260360A2d, null);
        meta_application_has_expired = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("is_mutual_following", 17, c260360A2d, null);
        meta_is_mutual_following = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("application_reason", 18, c260390A2g, null);
        meta_application_reason = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("last_7_days_gift_count_text", 19, c260390A2g, null);
        meta_last_7_days_gift_count_text = c21247917yk19;
        C21247917yk c21247917yk20 = new C21247917yk("fan_ticket", 20, c260390A2g, null);
        meta_fan_ticket = c21247917yk20;
        C21247917yk c21247917yk21 = new C21247917yk("offset", 21, c0a2z, null);
        meta_offset = c21247917yk21;
        C21247917yk c21247917yk22 = new C21247917yk("rank", 22, c0a2z, null);
        meta_rank = c21247917yk22;
        C21247917yk c21247917yk23 = new C21247917yk("is_add_price", 23, c260360A2d, null);
        meta_is_add_price = c21247917yk23;
        C21247917yk c21247917yk24 = new C21247917yk("add_price_time_ms", 24, c0a2z, null);
        meta_add_price_time_ms = c21247917yk24;
        C21247917yk c21247917yk25 = new C21247917yk("is_anonymous", 27, c260360A2d, null);
        meta_is_anonymous = c21247917yk25;
        C21247917yk c21247917yk26 = new C21247917yk("mic_pos_tag_info", 26, new C21247617yh("webcast.data.MicPosTagInfo"), new AObjectS15S0000000_5(42));
        meta_mic_pos_tag_info = c21247917yk26;
        C21247917yk c21247917yk27 = new C21247917yk("invitor", 30, new C21247617yh("webcast.data.User"), new AObjectS15S0000000_5(44));
        meta_invitor = c21247917yk27;
        C21247917yk c21247917yk28 = new C21247917yk("apply_type", 31, c260330A2a, null);
        meta_apply_type = c21247917yk28;
        C21247917yk c21247917yk29 = new C21247917yk("paid_amount", 28, c0a2z, null);
        meta_paid_amount = c21247917yk29;
        C21247917yk c21247917yk30 = new C21247917yk("join_teamfight_info", 29, new C21247617yh("webcast.data.JoinTeamfightInfo"), new AObjectS15S0000000_5(47));
        meta_join_teamfight_info = c21247917yk30;
        C21247917yk c21247917yk31 = new C21247917yk("high_score_song_tag", 32, new C21247617yh("webcast.data.UserHighScoreSongTag"), new AObjectS15S0000000_5(50));
        meta_high_score_song_tag = c21247917yk31;
        C21247917yk c21247917yk32 = new C21247917yk("already_invited", 33, c260360A2d, null);
        meta_already_invited = c21247917yk32;
        C21247917yk c21247917yk33 = new C21247917yk("tags", 35, new C1607280rop(new C21247617yh("webcast.data.ListTag")), new AObjectS15S0000000_5(53));
        meta_tags = c21247917yk33;
        C21247917yk c21247917yk34 = new C21247917yk("event_info", 36, new C21247617yh("webcast.data.ListUserEventInfo"), new AObjectS15S0000000_5(55));
        meta_event_info = c21247917yk34;
        C21247917yk c21247917yk35 = new C21247917yk("order_song_count", 34, c0a2z, null);
        meta_order_song_count = c21247917yk35;
        C21247917yk c21247917yk36 = new C21247917yk("is_active", 37, c260360A2d, null);
        meta_is_active = c21247917yk36;
        C21247917yk c21247917yk37 = new C21247917yk("button_text", 38, c260390A2g, null);
        meta_button_text = c21247917yk37;
        C21247917yk c21247917yk38 = new C21247917yk("tag", 39, new C21247617yh("webcast.data.ListUserTag"), new AObjectS15S0000000_5(58));
        meta_tag = c21247917yk38;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk26, c21247917yk3, c21247917yk30, c21247917yk7, c21247917yk4, c21247917yk9, c21247917yk19, c21247917yk34, c21247917yk22, c21247917yk38, c21247917yk12, c21247917yk18, c21247917yk31, c21247917yk11, c21247917yk32, c21247917yk36, c21247917yk6, c21247917yk21, c21247917yk35, c21247917yk27, c21247917yk33, c21247917yk5, c21247917yk17, c21247917yk2, c21247917yk16, c21247917yk20, c21247917yk8, c21247917yk10, c21247917yk14, c21247917yk25, c21247917yk24, c21247917yk29, c21247917yk13, c21247917yk37, c21247917yk, c21247917yk15, c21247917yk23, c21247917yk28};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(WaitingListUser.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.WaitingListUser");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 38);
        META = new C21247817yj(WaitingListUser.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setEventInfoFlex(IListUserEventInfo iListUserEventInfo) {
        setEventInfo(iListUserEventInfo);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setHasApplied(boolean z) {
        this.isHasApplied = z;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setUserFlex(IBaseUser iBaseUser) {
        setUser(iBaseUser);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setSongListFlex(List<KtvMusic> list) {
        setSongList(KotlinTypeUtilsKt.LIZ(list));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setInvitorFlex(IBaseUser iBaseUser) {
        Intrinsics.checkNotNull(iBaseUser, "null cannot be cast to non-null type com.bytedance.android.live.base.model.user.IBaseUser");
        setInvitor(iBaseUser);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setJoinTeamFightInfoFlex(ITeamFightJoinTeamInfo iTeamFightJoinTeamInfo) {
        TeamFightJoinTeamInfo teamFightJoinTeamInfo;
        if (iTeamFightJoinTeamInfo instanceof TeamFightJoinTeamInfo) {
            teamFightJoinTeamInfo = (TeamFightJoinTeamInfo) iTeamFightJoinTeamInfo;
        } else {
            teamFightJoinTeamInfo = null;
        }
        setJoinTeamFightInfo(teamFightJoinTeamInfo);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setMicPosTagFlex(IMicPosTagInfo iMicPosTagInfo) {
        Intrinsics.checkNotNull(iMicPosTagInfo, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.model.MicPosTagInfo");
        setMicPosTag((MicPosTagInfo) iMicPosTagInfo);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser
    public void setUserHighScoreSongTagFlex(IUserHighScoreSongTag iUserHighScoreSongTag) {
        UserHighScoreSongTag userHighScoreSongTag;
        if (iUserHighScoreSongTag instanceof UserHighScoreSongTag) {
            userHighScoreSongTag = (UserHighScoreSongTag) iUserHighScoreSongTag;
        } else {
            userHighScoreSongTag = null;
        }
        setUserHighScoreSongTag(userHighScoreSongTag);
    }

    public final boolean isSameKtvMusic(List<KtvMusic> list) {
        if (getSongList() == null && list == null) {
            return true;
        }
        if (getSongList() == null || list == null) {
            return false;
        }
        List<KtvMusic> songList = getSongList();
        Intrinsics.checkNotNull(songList);
        int size = songList.size();
        for (int i = 0; i < size; i++) {
            List<KtvMusic> songList2 = getSongList();
            Intrinsics.checkNotNull(songList2);
            if (!songList2.get(i).LJJIJIIJIL(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WaitingListUser(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.userDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_user, null);
        this.micPosTagDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_mic_pos_tag_info, null);
        this.invitorDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_invitor, null);
        this.joinTeamFightInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_join_teamfight_info, null);
        this.userHighScoreSongTagDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_high_score_song_tag, null);
        this.eventInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_event_info, null);
        this.tagDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_tag, null);
        getDataNode().initWith(reader, META);
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x01ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean equals(java.lang.Object r7) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.model.WaitingListUser.equals(java.lang.Object):boolean");
    }
}
