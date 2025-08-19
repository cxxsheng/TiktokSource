package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AXH;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleMessageScoreFlexImpl extends FlexModelBase<IBattleMessageScore> implements IBattleMessageScore, C07WH {
    public final long battleRank;
    public final long buffScoreRatio;
    public final String curAddScoreText;
    public final boolean isHugeRewardPk;
    public final boolean isMultiPkTeamRelativeText;
    public final long multiPkTeamRank;
    public final long multiPkTeamScore;
    public final String multiPkTeamScoreText;
    public final boolean newScoreOpen;
    public final boolean roomLikeTrigger;
    public long score;
    public String scoreRelativeText;
    public String scoreText;
    public final Long scoreVersion;
    public final String userId;

    public IBattleMessageScoreFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleMessageScore.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageScore, X.InterfaceC20899116ja
    public long getBattleRank() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageScore.Companion.getClass();
        return ((Long) dataNode.get(C0AXH.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageScore
    public long getBuffScoreRatio() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageScore.Companion.getClass();
        return ((Long) dataNode.get(C0AXH.LJIILIIL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageScore
    public String getCurAddScoreText() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageScore.Companion.getClass();
        return (String) dataNode.get(C0AXH.LJIIL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageScore, X.InterfaceC20899116ja
    public long getMultiPkTeamRank() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageScore.Companion.getClass();
        return ((Long) dataNode.get(C0AXH.LJIIJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageScore, X.InterfaceC20899116ja
    public long getMultiPkTeamScore() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageScore.Companion.getClass();
        return ((Long) dataNode.get(C0AXH.LJIIIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageScore, X.InterfaceC20899116ja
    public String getMultiPkTeamScoreText() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageScore.Companion.getClass();
        return (String) dataNode.get(C0AXH.LJIIIIZZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageScore, X.InterfaceC20899116ja
    public boolean getNewScoreOpen() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageScore.Companion.getClass();
        return ((Boolean) dataNode.get(C0AXH.LJII, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageScore
    public boolean getRoomLikeTrigger() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageScore.Companion.getClass();
        return ((Boolean) dataNode.get(C0AXH.LJFF, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageScore
    public long getScore() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageScore.Companion.getClass();
        return ((Long) dataNode.get(C0AXH.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageScore, X.InterfaceC20899116ja
    public String getScoreRelativeText() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageScore.Companion.getClass();
        return (String) dataNode.get(C0AXH.LJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageScore, X.InterfaceC20899116ja
    public String getScoreText() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageScore.Companion.getClass();
        return (String) dataNode.get(C0AXH.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageScore
    public Long getScoreVersion() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageScore.Companion.getClass();
        return (Long) dataNode.get(C0AXH.LJIILJJIL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageScore
    public String getUserId() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageScore.Companion.getClass();
        Long l = (Long) dataNode.get(C0AXH.LJIILL, null);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageScore, X.InterfaceC20899116ja
    public boolean isHugeRewardPk() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageScore.Companion.getClass();
        return ((Boolean) dataNode.get(C0AXH.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageScore, X.InterfaceC20899116ja
    public boolean isMultiPkTeamRelativeText() {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageScore.Companion.getClass();
        return ((Boolean) dataNode.get(C0AXH.LJIIJJI, Boolean.FALSE)).booleanValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleMessageScoreFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBattleMessageScore.Companion.getClass();
        dataNode.initWith(reader, C0AXH.LJIILLIIL);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageScore
    public void setScore(long j) {
        FlexDataNode dataNode = getDataNode();
        IBattleMessageScore.Companion.getClass();
        dataNode.set(C0AXH.LIZJ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageScore
    public void setScoreRelativeText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IBattleMessageScore.Companion.getClass();
        dataNode.set(C0AXH.LJ, value);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMessageScore
    public void setScoreText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IBattleMessageScore.Companion.getClass();
        dataNode.set(C0AXH.LIZLLL, value);
    }
}
