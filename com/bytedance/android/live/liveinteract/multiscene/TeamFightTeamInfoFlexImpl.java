package com.bytedance.android.live.liveinteract.multiscene;

import X.C07WH;
import X.C0AMA;
import com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkmicTeamfightBonusInfo;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class TeamFightTeamInfoFlexImpl extends FlexModelBase<TeamFightTeamInfo> implements TeamFightTeamInfo, C07WH {
    public long _ownerId;
    public final String _ownerOpenId;
    public ILinkmicTeamfightBonusInfo bonusInfo;
    public NullableCachedModelProperty<ILinkmicTeamfightBonusInfo> bonusInfoDelegate;
    public String bonusScore;
    public ITeamFightPlayer.ITeamFightContributors contributors;
    public NullableCachedModelProperty<ITeamFightPlayer.ITeamFightContributors> contributorsDelegate;
    public boolean isScoreFuzzy;
    public Long maxMember;
    public List<? extends ITeamFightPlayer> players;
    public List<Long> positionList;
    public long score;
    public String scoreFuzzy;
    public String scoreStr;
    public ITeamContributorTopList teamContributorTopList;
    public NullableCachedModelProperty<ITeamContributorTopList> teamContributorTopListDelegate;
    public long teamId;
    public String teamIdStr;

    @Override // com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo
    public ILinkmicTeamfightBonusInfo getBonusInfo() {
        return this.bonusInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo
    public ITeamFightPlayer.ITeamFightContributors getContributors() {
        return this.contributorsDelegate.getValue();
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo
    public ITeamContributorTopList getTeamContributorTopList() {
        return this.teamContributorTopListDelegate.getValue();
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo
    public void setBonusInfo(ILinkmicTeamfightBonusInfo iLinkmicTeamfightBonusInfo) {
        this.bonusInfoDelegate.setValue(iLinkmicTeamfightBonusInfo);
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo
    public void setContributors(ITeamFightPlayer.ITeamFightContributors iTeamFightContributors) {
        this.contributorsDelegate.setValue(iTeamFightContributors);
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo
    public void setTeamContributorTopList(ITeamContributorTopList iTeamContributorTopList) {
        this.teamContributorTopListDelegate.setValue(iTeamContributorTopList);
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo
    public String getBonusScore() {
        FlexDataNode dataNode = getDataNode();
        TeamFightTeamInfo.Companion.getClass();
        return (String) dataNode.get(C0AMA.LJIILIIL, null);
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo
    public Long getMaxMember() {
        FlexDataNode dataNode = getDataNode();
        TeamFightTeamInfo.Companion.getClass();
        return (Long) dataNode.get(C0AMA.LJIILL, null);
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo
    public List<ITeamFightPlayer> getPlayers() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        TeamFightTeamInfo.Companion.getClass();
        return (List) dataNode.get(C0AMA.LJIIJ, arrayList);
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo
    public List<Long> getPositionList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        TeamFightTeamInfo.Companion.getClass();
        return (List) dataNode.get(C0AMA.LJIIIZ, arrayList);
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo
    public long getScore() {
        FlexDataNode dataNode = getDataNode();
        TeamFightTeamInfo.Companion.getClass();
        return ((Long) dataNode.get(C0AMA.LJFF, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo
    public String getScoreFuzzy() {
        FlexDataNode dataNode = getDataNode();
        TeamFightTeamInfo.Companion.getClass();
        return (String) dataNode.get(C0AMA.LJII, null);
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo
    public String getScoreStr() {
        FlexDataNode dataNode = getDataNode();
        TeamFightTeamInfo.Companion.getClass();
        return (String) dataNode.get(C0AMA.LJI, null);
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo
    public long getTeamId() {
        FlexDataNode dataNode = getDataNode();
        TeamFightTeamInfo.Companion.getClass();
        return ((Long) dataNode.get(C0AMA.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo
    public String getTeamIdStr() {
        FlexDataNode dataNode = getDataNode();
        TeamFightTeamInfo.Companion.getClass();
        return (String) dataNode.get(C0AMA.LIZJ, null);
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo
    public long get_ownerId() {
        FlexDataNode dataNode = getDataNode();
        TeamFightTeamInfo.Companion.getClass();
        return ((Long) dataNode.get(C0AMA.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo
    public String get_ownerOpenId() {
        FlexDataNode dataNode = getDataNode();
        TeamFightTeamInfo.Companion.getClass();
        return (String) dataNode.get(C0AMA.LJ, "");
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo
    public boolean isScoreFuzzy() {
        FlexDataNode dataNode = getDataNode();
        TeamFightTeamInfo.Companion.getClass();
        return ((Boolean) dataNode.get(C0AMA.LJIIL, Boolean.FALSE)).booleanValue();
    }

    public TeamFightTeamInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(TeamFightTeamInfo.class));
        TeamFightTeamInfo.Companion.getClass();
        this.contributorsDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AMA.LJIIIIZZ, null);
        this.bonusInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AMA.LJIIJJI, null);
        this.teamContributorTopListDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AMA.LJIILJJIL, null);
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo
    public void setBonusScore(String str) {
        FlexDataNode dataNode = getDataNode();
        TeamFightTeamInfo.Companion.getClass();
        dataNode.set(C0AMA.LJIILIIL, str);
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo
    public void setMaxMember(Long l) {
        FlexDataNode dataNode = getDataNode();
        TeamFightTeamInfo.Companion.getClass();
        dataNode.set(C0AMA.LJIILL, l);
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo
    public void setPlayers(List<? extends ITeamFightPlayer> list) {
        FlexDataNode dataNode = getDataNode();
        TeamFightTeamInfo.Companion.getClass();
        dataNode.set(C0AMA.LJIIJ, list);
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo
    public void setPositionList(List<Long> list) {
        FlexDataNode dataNode = getDataNode();
        TeamFightTeamInfo.Companion.getClass();
        dataNode.set(C0AMA.LJIIIZ, list);
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo
    public void setScoreFuzzy(String str) {
        FlexDataNode dataNode = getDataNode();
        TeamFightTeamInfo.Companion.getClass();
        dataNode.set(C0AMA.LJII, str);
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo
    public void setScoreStr(String str) {
        FlexDataNode dataNode = getDataNode();
        TeamFightTeamInfo.Companion.getClass();
        dataNode.set(C0AMA.LJI, str);
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo
    public void setTeamIdStr(String str) {
        FlexDataNode dataNode = getDataNode();
        TeamFightTeamInfo.Companion.getClass();
        dataNode.set(C0AMA.LIZJ, str);
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo
    public void setScore(long j) {
        FlexDataNode dataNode = getDataNode();
        TeamFightTeamInfo.Companion.getClass();
        dataNode.set(C0AMA.LJFF, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo
    public void setScoreFuzzy(boolean z) {
        FlexDataNode dataNode = getDataNode();
        TeamFightTeamInfo.Companion.getClass();
        dataNode.set(C0AMA.LJIIL, Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo
    public void setTeamId(long j) {
        FlexDataNode dataNode = getDataNode();
        TeamFightTeamInfo.Companion.getClass();
        dataNode.set(C0AMA.LIZIZ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo
    public void set_ownerId(long j) {
        FlexDataNode dataNode = getDataNode();
        TeamFightTeamInfo.Companion.getClass();
        dataNode.set(C0AMA.LIZLLL, Long.valueOf(j));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TeamFightTeamInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        TeamFightTeamInfo.Companion.getClass();
        this.contributorsDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AMA.LJIIIIZZ, null);
        this.bonusInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AMA.LJIIJJI, null);
        this.teamContributorTopListDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AMA.LJIILJJIL, null);
        getDataNode().initWith(reader, C0AMA.LJIILLIIL);
    }
}
