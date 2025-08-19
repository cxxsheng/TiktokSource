package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C268300AWr;
import com.bytedance.android.live.api.IImageModel;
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
public class IBattleRecordsSeasonInfoFlexImpl extends FlexModelBase<IBattleRecordsSeasonInfo> implements IBattleRecordsSeasonInfo, C07WH {
    public final IImageModel rankBadge;
    public NullableCachedModelProperty<IImageModel> rankBadgeDelegate;
    public final String rankDetail;
    public final String scheme;

    @Override // com.bytedance.android.livesdk.link.model.IBattleRecordsSeasonInfo
    public IImageModel getRankBadge() {
        return this.rankBadgeDelegate.getValue();
    }

    public IBattleRecordsSeasonInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleRecordsSeasonInfo.class));
        IBattleRecordsSeasonInfo.Companion.getClass();
        this.rankBadgeDelegate = new NullableCachedModelProperty<>(getDataNode(), C268300AWr.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRecordsSeasonInfo
    public String getRankDetail() {
        FlexDataNode dataNode = getDataNode();
        IBattleRecordsSeasonInfo.Companion.getClass();
        return (String) dataNode.get(C268300AWr.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRecordsSeasonInfo
    public String getScheme() {
        FlexDataNode dataNode = getDataNode();
        IBattleRecordsSeasonInfo.Companion.getClass();
        return (String) dataNode.get(C268300AWr.LIZLLL, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleRecordsSeasonInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleRecordsSeasonInfo.Companion.getClass();
        this.rankBadgeDelegate = new NullableCachedModelProperty<>(getDataNode(), C268300AWr.LIZJ, null);
        getDataNode().initWith(reader, C268300AWr.LJ);
    }
}
