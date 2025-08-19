package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AXG;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleDataScoreFlexImpl extends FlexModelBase<IBattleDataScore> implements IBattleDataScore, C07WH {
    public final long battleRank;
    public final int bonus;
    public final IBattleStarActivityGrade grade;
    public NullableCachedModelProperty<IBattleStarActivityGrade> gradeDelegate;
    public final boolean isHugeRewardPk;
    public final boolean isMultiPkTeamRelativeText;
    public final long multiPkTeamRank;
    public final long multiPkTeamScore;
    public final String multiPkTeamScoreText;
    public final boolean newScoreOpen;
    public final int rank;
    public final boolean roomLikeTrigger;
    public int score;
    public final boolean scoreRelative;
    public String scoreRelativeText;
    public String scoreText;
    public final Long scoreVersion;
    public final String userId;

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataScore
    public IBattleStarActivityGrade getGrade() {
        return this.gradeDelegate.getValue();
    }

    public IBattleDataScoreFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleDataScore.class));
        IBattleDataScore.Companion.getClass();
        this.gradeDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXG.LJII, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataScore, X.InterfaceC20899116ja
    public long getBattleRank() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataScore.Companion.getClass();
        return ((Long) dataNode.get(C0AXG.LJIIJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataScore
    public int getBonus() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataScore.Companion.getClass();
        return ((Integer) dataNode.get(C0AXG.LJFF, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataScore, X.InterfaceC20899116ja
    public long getMultiPkTeamRank() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataScore.Companion.getClass();
        return ((Long) dataNode.get(C0AXG.LJIILJJIL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataScore, X.InterfaceC20899116ja
    public long getMultiPkTeamScore() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataScore.Companion.getClass();
        return ((Long) dataNode.get(C0AXG.LJIILIIL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataScore, X.InterfaceC20899116ja
    public String getMultiPkTeamScoreText() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataScore.Companion.getClass();
        return (String) dataNode.get(C0AXG.LJIIL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataScore, X.InterfaceC20899116ja
    public boolean getNewScoreOpen() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataScore.Companion.getClass();
        return ((Boolean) dataNode.get(C0AXG.LJIIJJI, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataScore
    public int getRank() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataScore.Companion.getClass();
        return ((Integer) dataNode.get(C0AXG.LJI, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataScore
    public boolean getRoomLikeTrigger() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataScore.Companion.getClass();
        return ((Boolean) dataNode.get(C0AXG.LJIIIZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataScore
    public int getScore() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataScore.Companion.getClass();
        return ((Integer) dataNode.get(C0AXG.LIZJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataScore
    public boolean getScoreRelative() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataScore.Companion.getClass();
        return ((Boolean) dataNode.get(C0AXG.LJIIIIZZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataScore, X.InterfaceC20899116ja
    public String getScoreRelativeText() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataScore.Companion.getClass();
        return (String) dataNode.get(C0AXG.LJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataScore, X.InterfaceC20899116ja
    public String getScoreText() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataScore.Companion.getClass();
        return (String) dataNode.get(C0AXG.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataScore
    public Long getScoreVersion() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataScore.Companion.getClass();
        return (Long) dataNode.get(C0AXG.LJIILLIIL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataScore
    public String getUserId() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataScore.Companion.getClass();
        Long l = (Long) dataNode.get(C0AXG.LJIIZILJ, 0L);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataScore, X.InterfaceC20899116ja
    public boolean isHugeRewardPk() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataScore.Companion.getClass();
        return ((Boolean) dataNode.get(C0AXG.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataScore, X.InterfaceC20899116ja
    public boolean isMultiPkTeamRelativeText() {
        FlexDataNode dataNode = getDataNode();
        IBattleDataScore.Companion.getClass();
        return ((Boolean) dataNode.get(C0AXG.LJIILL, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataScore
    public void setScore(int i) {
        FlexDataNode dataNode = getDataNode();
        IBattleDataScore.Companion.getClass();
        dataNode.set(C0AXG.LIZJ, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataScore
    public void setScoreRelativeText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IBattleDataScore.Companion.getClass();
        dataNode.set(C0AXG.LJ, value);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataScore
    public void setScoreText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IBattleDataScore.Companion.getClass();
        dataNode.set(C0AXG.LIZLLL, value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleDataScoreFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleDataScore.Companion.getClass();
        this.gradeDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXG.LJII, null);
        getDataNode().initWith(reader, C0AXG.LJIJ);
    }
}
