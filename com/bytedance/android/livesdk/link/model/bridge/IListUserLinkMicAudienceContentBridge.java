package com.bytedance.android.livesdk.link.model.bridge;

import X.InterfaceC21248217yn;
import com.bytedance.android.liveinteract.multianchor.model.IMicDress;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IListUserLinkMicAudienceContentBridge extends FlexModel<IListUserLinkMicAudienceContentBridge> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getAiGuestType();

    long getAppId();

    long getChorusGuestStatus();

    long getClientVersion();

    long getCurrentTime();

    String getDevicePlatform();

    long getExpectLeaveTime();

    long getFanTicket();

    String getFanTicketFuzzyStr();

    String getFanTicketRealStr();

    long getJoinChannelTime();

    Linkmic2DAvatar getLinkmic2DAvatar();

    int getListUserRole();

    IMicDress getMicDress();

    long getOriginLinkType();

    long getPaidCount();

    List<String> getRankUserIds();

    long getSelfDisciplineDurationTime();

    long getSelfDisciplineStartTime();

    long getSelfDisciplineTargetDuration();

    int getThemedCompetitionRole();

    boolean isAnonymous();

    boolean isEnlarged();

    boolean isHost();

    void setAiGuestType(int i);

    void setAppId(long j);

    void setChorusGuestStatus(long j);

    void setClientVersion(long j);

    void setCurrentTime(long j);

    void setDevicePlatform(String str);

    void setExpectLeaveTime(long j);

    void setFanTicket(long j);

    void setFanTicketFuzzyStr(String str);

    void setFanTicketRealStr(String str);

    void setHost(boolean z);

    void setJoinChannelTime(long j);

    void setLinkmic2DAvatar(Linkmic2DAvatar linkmic2DAvatar);

    void setListUserRole(int i);

    void setMicDress(IMicDress iMicDress);

    void setOriginLinkType(long j);

    void setSelfDisciplineDurationTime(long j);

    void setSelfDisciplineTargetDuration(long j);

    void setThemedCompetitionRole(int i);
}
