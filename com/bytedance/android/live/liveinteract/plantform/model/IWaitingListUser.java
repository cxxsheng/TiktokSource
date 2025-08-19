package com.bytedance.android.live.liveinteract.plantform.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.message.model.IUserHighScoreSongTag;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IWaitingListUser extends FlexModel<IWaitingListUser> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getAddPriceTime();

    boolean getAlreadyInvited();

    long getAppId();

    String getApplyReason();

    int getApplyType();

    String getButtonText();

    long getClientVersion();

    String getDevicePlatform();

    IListUserEventInfo getEventInfo();

    IListUserEventInfo getEventInfoFlex();

    String getFanTicket();

    boolean getHasExpired();

    IBaseUser getInvitorFlex();

    ITeamFightJoinTeamInfo getJoinTeamFightInfoFlex();

    String getLast7DaysGiftCountTxt();

    long getLinkmicId();

    String getLinkmicIdStr();

    int getListUserFromType();

    int getListUserType();

    int getMLinkStatus();

    int getMLinkType();

    int getMRoleType();

    IMicPosTagInfo getMicPosTagFlex();

    long getModifyTime();

    long getOffset();

    long getOrderedSongCount();

    long getPaidAmount();

    long getRank();

    int getSilenceStatus();

    List<KtvMusic> getSongListFlex();

    ListUserTag getTag();

    List<IListTag> getTags();

    IBaseUser getUserFlex();

    IUserHighScoreSongTag getUserHighScoreSongTagFlex();

    int getUserPosition();

    boolean isActive();

    boolean isAddPrice();

    boolean isAnonymous();

    boolean isHasApplied();

    boolean isMutualFollow();

    void setActive(boolean z);

    void setAddPrice(boolean z);

    void setAddPriceTime(long j);

    void setAlreadyInvited(boolean z);

    void setAnonymous(boolean z);

    void setAppId(long j);

    void setApplyReason(String str);

    void setApplyType(int i);

    void setButtonText(String str);

    void setClientVersion(long j);

    void setDevicePlatform(String str);

    void setEventInfo(IListUserEventInfo iListUserEventInfo);

    void setEventInfoFlex(IListUserEventInfo iListUserEventInfo);

    void setFanTicket(String str);

    void setHasApplied(boolean z);

    void setHasExpired(boolean z);

    void setInvitorFlex(IBaseUser iBaseUser);

    void setJoinTeamFightInfoFlex(ITeamFightJoinTeamInfo iTeamFightJoinTeamInfo);

    void setLast7DaysGiftCountTxt(String str);

    void setLinkmicId(long j);

    void setLinkmicIdStr(String str);

    void setListUserFromType(int i);

    void setListUserType(int i);

    void setMLinkStatus(int i);

    void setMLinkType(int i);

    void setMRoleType(int i);

    void setMicPosTagFlex(IMicPosTagInfo iMicPosTagInfo);

    void setModifyTime(long j);

    void setMutualFollow(boolean z);

    void setOffset(long j);

    void setOrderedSongCount(long j);

    void setPaidAmount(long j);

    void setRank(long j);

    void setSilenceStatus(int i);

    void setSongListFlex(List<KtvMusic> list);

    void setTag(ListUserTag listUserTag);

    void setTags(List<? extends IListTag> list);

    void setUserFlex(IBaseUser iBaseUser);

    void setUserHighScoreSongTagFlex(IUserHighScoreSongTag iUserHighScoreSongTag);

    void setUserPosition(int i);
}
