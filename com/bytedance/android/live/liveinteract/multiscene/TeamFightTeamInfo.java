package com.bytedance.android.live.liveinteract.multiscene;

import X.C0AMA;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkmicTeamfightBonusInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface TeamFightTeamInfo extends FlexModel<TeamFightTeamInfo> {
    public static final C0AMA Companion = C0AMA.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    ILinkmicTeamfightBonusInfo getBonusInfo();

    String getBonusScore();

    ITeamFightPlayer.ITeamFightContributors getContributors();

    Long getMaxMember();

    List<ITeamFightPlayer> getPlayers();

    List<Long> getPositionList();

    long getScore();

    String getScoreFuzzy();

    String getScoreStr();

    ITeamContributorTopList getTeamContributorTopList();

    long getTeamId();

    String getTeamIdStr();

    long get_ownerId();

    String get_ownerOpenId();

    boolean isScoreFuzzy();

    void setBonusInfo(ILinkmicTeamfightBonusInfo iLinkmicTeamfightBonusInfo);

    void setBonusScore(String str);

    void setContributors(ITeamFightPlayer.ITeamFightContributors iTeamFightContributors);

    void setMaxMember(Long l);

    void setPlayers(List<? extends ITeamFightPlayer> list);

    void setPositionList(List<Long> list);

    void setScore(long j);

    void setScoreFuzzy(String str);

    void setScoreFuzzy(boolean z);

    void setScoreStr(String str);

    void setTeamContributorTopList(ITeamContributorTopList iTeamContributorTopList);

    void setTeamId(long j);

    void setTeamIdStr(String str);

    void set_ownerId(long j);
}
