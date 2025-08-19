package com.bytedance.android.live.liveinteract.plantform.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfo;
import com.bytedance.android.liveinteract.multianchor.model.IMicDress;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.Linkmic2DAvatar;
import com.bytedance.android.livesdk.message.model.IUserHighScoreSongTag;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ICityEffect;
import com.bytedance.android.livesdkapi.depend.model.live.linker.IMatchEffect;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes52.dex */
public interface ILinkPlayerInfoBridge extends FlexModel<ILinkPlayerInfoBridge>, ILinkUserInfo {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getActiveName();

    long getAddPriceTime();

    int getAiGuestType();

    boolean getAlreadyInvited();

    long getAppId();

    int getApplyType();

    int getApplyTypeNew();

    IBaseUser getBaseUser();

    String getButtonText();

    long getChorusGuestStatus();

    ICityEffect getCityEffect();

    int getClientUIPosition();

    long getClientVersion();

    String getCornerMarkUrl();

    String getDevicePlatform();

    IListUserEventInfo getEventInfo();

    long getExpectLeaveTime();

    long getFanTicket();

    String getFanTicketDisplayStr();

    String getFuzzyFanTicket();

    String getInteractId();

    int getInteractingState();

    IInviteListUserInfo getInviteListUserInfo();

    int getInviteeType();

    IBaseUser getInvitor();

    long getJoinChannelTime();

    ITeamFightJoinTeamInfo getJoinTeamFightInfo();

    Long getKSongUid();

    long getLastActiveTimeMillis();

    long getLastInvitedTimeMillis();

    long getLinkDuration();

    long getLinkMicPosTagType();

    String getLinkMicUniqueIdStr();

    long getLinkRoomId();

    int getLinkStatus();

    int getLinkType();

    ILinkedListUserInfo getLinkedListUserInfo();

    Linkmic2DAvatar getLinkmic2DAvatar();

    int getListUserFromType();

    int getListUserRole();

    int getListUserType();

    String getLocation();

    long getMFanTicket();

    String getMInteractIdStr();

    IBaseUser getMInvitor();

    boolean getMIsJoinUser();

    String getMLinkMicUniqueIdStr();

    int getMLinkStatus();

    int getMLinkType();

    long getMModifyTime();

    int getMRoleType();

    IMatchEffect getMatchEffect();

    long getMcStatus();

    int getMediaType();

    IMicDress getMicDress();

    IMicPosTagInfo getMicPosTagInfo();

    long getModifyTime();

    long getModifyTimeInNano();

    long getOrderedSongCount();

    long getOriginLinkType();

    Map.Entry<Long, IRoomLinkerContentBridge> getOtherRoomInfo();

    long getPaidAmount();

    long getPaidCount();

    long getPaidLinkCurrentTime();

    int getPaidMoney();

    int getPositionType();

    long getRank();

    int getRoleType();

    int getRoomLinkSilenceStatus();

    long getSelfDisciplineDuration();

    long getSelfDisciplineDurationTime();

    long getSelfDisciplineTargetDuration();

    boolean getShowCityEffect();

    int getSilenceStatus();

    List<KtvMusic> getSongList();

    int getStats();

    ListUserTag getTag();

    List<IListTag> getTags();

    int getTalkState();

    int getThemedCompetitionRole();

    IBaseUser getUser();

    IUserHighScoreSongTag getUserHighScoreSongTag();

    int getUserPosition();

    int getUserPositionFlex();

    long getUserRelationType();

    int getVerifyStatus();

    IWaitingListUserInfo getWaitingListUserInfo();

    boolean isActive();

    boolean isAddPrice();

    boolean isAlreadyInvited();

    boolean isAnchorPlayer();

    boolean isAnonymous();

    boolean isBackground();

    boolean isEnlarged();

    boolean isEqual(ILinkPlayerInfoBridge iLinkPlayerInfoBridge);

    boolean isHasApplied();

    boolean isHasExposed();

    boolean isHasInvited();

    boolean isHost();

    boolean isInviting();

    boolean isIsAddPrice();

    boolean isIsAnonymous();

    boolean isIsEnlarged();

    boolean isIsHost();

    boolean isLinkRoomUser();

    boolean isOpenSendGift();

    boolean isPaidUserLeave();

    boolean isSelfBackground();

    boolean isSelfPreOn();

    void setActiveName(String str);

    void setAddPrice(boolean z);

    void setAddPriceTime(long j);

    void setAiGuestType(int i);

    void setAlreadyInvited(boolean z);

    void setAnchorPlayer(boolean z);

    void setAnonymous(boolean z);

    void setAppId(long j);

    void setApplyType(int i);

    void setApplyTypeNew(int i);

    void setBackground(boolean z);

    void setButtonText(String str);

    void setChorusGuestStatus(long j);

    void setCityEffect(ICityEffect iCityEffect);

    void setClientUIPosition(int i);

    void setClientVersion(long j);

    void setCornerMarkUrl(String str);

    void setDevicePlatform(String str);

    void setEnlarged(boolean z);

    void setEventInfo(IListUserEventInfo iListUserEventInfo);

    void setFanTicket(long j);

    void setFanTicketDisplayStr(String str);

    void setFuzzyFanTicket(String str);

    void setHasApplied(boolean z);

    void setHasExposed(boolean z);

    void setHasInvited(boolean z);

    void setHost(boolean z);

    void setInteractId(String str);

    void setInteractingState(int i);

    void setInviting(boolean z);

    void setInvitor(IBaseUser iBaseUser);

    void setJoinTeamFightInfo(ITeamFightJoinTeamInfo iTeamFightJoinTeamInfo);

    void setKSongUid(Long l);

    void setLastInvitedTimeMillis(long j);

    void setLinkDuration(long j);

    void setLinkMicUniqueIdStr(String str);

    void setLinkRoomId(long j);

    void setLinkRoomUser(boolean z);

    void setLinkStatus(int i);

    void setLinkType(int i);

    void setLinkedListUserInfo(ILinkedListUserInfo iLinkedListUserInfo);

    void setLinkmic2DAvatar(Linkmic2DAvatar linkmic2DAvatar);

    void setListUserFromType(int i);

    void setListUserRole(int i);

    void setListUserType(int i);

    void setLocation(String str);

    void setMInteractIdStr(String str);

    void setMIsJoinUser(boolean z);

    void setMLinkMicUniqueIdStr(String str);

    void setMatchEffect(IMatchEffect iMatchEffect);

    void setMcStatus(long j);

    void setMediaType(int i);

    void setMicDress(IMicDress iMicDress);

    void setMicPosTagInfo(IMicPosTagInfo iMicPosTagInfo);

    void setModifyTime(long j);

    void setModifyTimeInNano(long j);

    void setOpenSendGift(boolean z);

    void setOrderedSongCount(long j);

    void setOriginLinkType(long j);

    void setOtherRoomInfo(Map.Entry<Long, ? extends IRoomLinkerContentBridge> entry);

    void setPaidAmount(long j);

    void setPaidCount(long j);

    void setPaidMoney(int i);

    void setPaidUserLeave(boolean z);

    void setPositionType(int i);

    void setRank(long j);

    void setRoleType(int i);

    void setRoomLinkSilenceStatus(int i);

    void setSelfBackground(boolean z);

    void setSelfDisciplineDuration(long j);

    void setSelfDisciplineDurationTime(long j);

    void setSelfDisciplineTargetDuration(long j);

    void setSelfPreOn(boolean z);

    void setShowCityEffect(boolean z);

    void setSilenceStatus(int i);

    void setSongList(List<KtvMusic> list);

    void setStats(int i);

    void setTag(ListUserTag listUserTag);

    void setTags(List<? extends IListTag> list);

    void setTalkState(int i);

    void setThemedCompetitionRole(int i);

    void setUser(IBaseUser iBaseUser);

    void setUserHighScoreSongTag(IUserHighScoreSongTag iUserHighScoreSongTag);

    void setUserPosition(int i);

    void setUserPositionFlex(int i);

    void setVerifyStatus(int i);

    void setWaitingListUserInfo(IWaitingListUserInfo iWaitingListUserInfo);

    void update(ILinkPlayerInfoBridge iLinkPlayerInfoBridge);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes51.dex */
    public static final class McStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ McStatus[] $VALUES;
        public static final McStatus KTV_HOST;
        public static final McStatus UNKNOWN;

        public static EnumEntries<McStatus> getEntries() {
            return $ENTRIES;
        }

        public static McStatus[] values() {
            return (McStatus[]) $VALUES.clone();
        }

        static {
            McStatus mcStatus = new McStatus("UNKNOWN", 0);
            UNKNOWN = mcStatus;
            McStatus mcStatus2 = new McStatus("KTV_HOST", 1);
            KTV_HOST = mcStatus2;
            McStatus[] mcStatusArr = {mcStatus, mcStatus2};
            $VALUES = mcStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(mcStatusArr);
        }

        public static McStatus valueOf(String str) {
            return (McStatus) Enum.valueOf(McStatus.class, str);
        }

        public McStatus(String str, int i) {
        }
    }

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();

        public final String getUserNameWithCut(String str) {
            if (str != null) {
                if (str.length() > 6) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((Object) str.subSequence(0, 5));
                    sb.append("...");
                    return StringBuilderCache.release(sb);
                }
                return str;
            }
            return "";
        }
    }
}
