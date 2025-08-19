package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AWX;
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
public class IBattleInviteRankSeasonInfoFlexImpl extends FlexModelBase<IBattleInviteRankSeasonInfo> implements IBattleInviteRankSeasonInfo, C07WH {
    public final IImageModel rankAFrame;
    public CachedModelProperty<IImageModel> rankAFrameDelegate;
    public final IImageModel rankBadge;
    public CachedModelProperty<IImageModel> rankBadgeDelegate;
    public final String rankDetail;

    @Override // com.bytedance.android.livesdk.link.model.IBattleInviteRankSeasonInfo
    public IImageModel getRankAFrame() {
        return this.rankAFrameDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleInviteRankSeasonInfo
    public IImageModel getRankBadge() {
        return this.rankBadgeDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleInviteRankSeasonInfo
    public String getRankDetail() {
        FlexDataNode dataNode = getDataNode();
        IBattleInviteRankSeasonInfo.Companion.getClass();
        return (String) dataNode.get(C0AWX.LIZLLL, "");
    }

    public IBattleInviteRankSeasonInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleInviteRankSeasonInfo.class));
        IBattleInviteRankSeasonInfo.Companion.getClass();
        this.rankAFrameDelegate = new CachedModelProperty<>(getDataNode(), C0AWX.LIZIZ, null);
        this.rankBadgeDelegate = new CachedModelProperty<>(getDataNode(), C0AWX.LIZJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleInviteRankSeasonInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleInviteRankSeasonInfo.Companion.getClass();
        this.rankAFrameDelegate = new CachedModelProperty<>(getDataNode(), C0AWX.LIZIZ, null);
        this.rankBadgeDelegate = new CachedModelProperty<>(getDataNode(), C0AWX.LIZJ, null);
        getDataNode().initWith(reader, C0AWX.LJ);
    }
}
