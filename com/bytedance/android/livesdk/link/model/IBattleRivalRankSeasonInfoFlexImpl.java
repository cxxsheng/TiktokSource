package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AWR;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleRivalRankSeasonInfoFlexImpl extends FlexModelBase<IBattleRivalRankSeasonInfo> implements IBattleRivalRankSeasonInfo, C07WH {
    public final IImageModel rankBadge;
    public CachedModelProperty<IImageModel> rankBadgeDelegate;
    public final String rankDetail;

    @Override // com.bytedance.android.livesdk.link.model.IBattleRivalRankSeasonInfo
    public IImageModel getRankBadge() {
        return this.rankBadgeDelegate.getValue();
    }

    public IBattleRivalRankSeasonInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleRivalRankSeasonInfo.class));
        IBattleRivalRankSeasonInfo.Companion.getClass();
        this.rankBadgeDelegate = new CachedModelProperty<>(getDataNode(), C0AWR.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRivalRankSeasonInfo
    public String getRankDetail() {
        FlexDataNode dataNode = getDataNode();
        IBattleRivalRankSeasonInfo.Companion.getClass();
        return (String) dataNode.get(C0AWR.LIZIZ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleRivalRankSeasonInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleRivalRankSeasonInfo.Companion.getClass();
        this.rankBadgeDelegate = new CachedModelProperty<>(getDataNode(), C0AWR.LIZJ, null);
        getDataNode().initWith(reader, C0AWR.LIZLLL);
    }
}
