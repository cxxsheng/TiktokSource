package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0ACQ;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IMultiBattleFinishResponseFlexImpl extends FlexModelBase<IMultiBattleFinishResponse> implements IMultiBattleFinishResponse, C07WH {
    public final IBattleStatsMeta battleStats;
    public NullableCachedModelProperty<IBattleStatsMeta> battleStatsDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IMultiBattleFinishResponse
    public IBattleStatsMeta getBattleStats() {
        return this.battleStatsDelegate.getValue();
    }

    public IMultiBattleFinishResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IMultiBattleFinishResponse.class));
        IMultiBattleFinishResponse.Companion.getClass();
        this.battleStatsDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACQ.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IMultiBattleFinishResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IMultiBattleFinishResponse.Companion.getClass();
        this.battleStatsDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACQ.LIZIZ, null);
        getDataNode().initWith(reader, C0ACQ.LIZJ);
    }
}
