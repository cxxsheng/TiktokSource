package com.bytedance.android.live.liveinteract.multiscene;

import X.C0APS;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkMicTeamFightInfo extends FlexModel<ILinkMicTeamFightInfo> {
    public static final C0APS Companion = new Object() { // from class: X.0APS
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getCurrentTime();

    String getDressId();

    long getDuration();

    int getFightStatus();

    int getFightType();

    int getFinishReason();

    String getInitiatorAnchorId();

    String getInitiatorUserId();

    int getPkBarStyle();

    long getPunishDuration();

    long getPunishStartTime();

    ITeamfightRoomBattleContent getRoomBattleContent();

    int getScoreType();

    long getShowDuration();

    long getShowStartTime();

    long getStartTime();

    int getTeamBattleType();

    long getTeamFightId();

    String getTeamFightIdStr();

    List<TeamFightTeamInfo> getTeamInfos();

    Long getWinTeamId();

    String getWinTeamIdStr();

    void setFinishReason(int i);

    void setTeamBattleType(int i);

    void setTeamInfos(List<? extends TeamFightTeamInfo> list);
}
