package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AX2;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IRivalRankSeasonInfoFlexImpl extends FlexModelBase<IRivalRankSeasonInfo> implements IRivalRankSeasonInfo, C07WH {
    public final IImageModel bgImg;
    public CachedModelProperty<IImageModel> bgImgDelegate;
    public final String buttonText;
    public final boolean enableTab;
    public final boolean isUnlockedRank;
    public final IQualifyInfo qualifyInfo;
    public NullableCachedModelProperty<IQualifyInfo> qualifyInfoDelegate;
    public final IRankInfo rankInfo;
    public NullableCachedModelProperty<IRankInfo> rankInfoDelegate;
    public final String rankSchema;
    public final String ruleSchema;
    public final IScoreInfo scoreInfo;
    public NullableCachedModelProperty<IScoreInfo> scoreInfoDelegate;
    public final int seasonStatus;
    public final String unLockTxt;

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankSeasonInfo
    public IImageModel getBgImg() {
        return this.bgImgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankSeasonInfo
    public IQualifyInfo getQualifyInfo() {
        return this.qualifyInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankSeasonInfo
    public IRankInfo getRankInfo() {
        return this.rankInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankSeasonInfo
    public IScoreInfo getScoreInfo() {
        return this.scoreInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankSeasonInfo
    public String getButtonText() {
        FlexDataNode dataNode = getDataNode();
        IRivalRankSeasonInfo.Companion.getClass();
        return (String) dataNode.get(C0AX2.LJIIJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankSeasonInfo
    public boolean getEnableTab() {
        FlexDataNode dataNode = getDataNode();
        IRivalRankSeasonInfo.Companion.getClass();
        return ((Boolean) dataNode.get(C0AX2.LIZJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankSeasonInfo
    public String getRankSchema() {
        FlexDataNode dataNode = getDataNode();
        IRivalRankSeasonInfo.Companion.getClass();
        return (String) dataNode.get(C0AX2.LJII, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankSeasonInfo
    public String getRuleSchema() {
        FlexDataNode dataNode = getDataNode();
        IRivalRankSeasonInfo.Companion.getClass();
        return (String) dataNode.get(C0AX2.LJI, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankSeasonInfo
    public int getSeasonStatus() {
        FlexDataNode dataNode = getDataNode();
        IRivalRankSeasonInfo.Companion.getClass();
        return ((Integer) dataNode.get(C0AX2.LJIIIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankSeasonInfo
    public String getUnLockTxt() {
        FlexDataNode dataNode = getDataNode();
        IRivalRankSeasonInfo.Companion.getClass();
        return (String) dataNode.get(C0AX2.LJIIIIZZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalRankSeasonInfo
    public boolean isUnlockedRank() {
        FlexDataNode dataNode = getDataNode();
        IRivalRankSeasonInfo.Companion.getClass();
        return ((Boolean) dataNode.get(C0AX2.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    public IRivalRankSeasonInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IRivalRankSeasonInfo.class));
        IRivalRankSeasonInfo.Companion.getClass();
        this.rankInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AX2.LIZLLL, null);
        this.qualifyInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AX2.LJ, null);
        this.scoreInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AX2.LJFF, null);
        this.bgImgDelegate = new CachedModelProperty<>(getDataNode(), C0AX2.LJIIJJI, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IRivalRankSeasonInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IRivalRankSeasonInfo.Companion.getClass();
        this.rankInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AX2.LIZLLL, null);
        this.qualifyInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AX2.LJ, null);
        this.scoreInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AX2.LJFF, null);
        this.bgImgDelegate = new CachedModelProperty<>(getDataNode(), C0AX2.LJIIJJI, null);
        getDataNode().initWith(reader, C0AX2.LJIIL);
    }
}
