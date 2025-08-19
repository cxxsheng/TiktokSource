package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AE4;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleDataConfigResponseFlexImpl extends FlexModelBase<IBattleDataConfigResponse> implements IBattleDataConfigResponse, C07WH {
    public final ISelfDataConfig selfConfig;
    public NullableCachedModelProperty<ISelfDataConfig> selfConfigDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IBattleDataConfigResponse
    public ISelfDataConfig getSelfConfig() {
        return this.selfConfigDelegate.getValue();
    }

    public IBattleDataConfigResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleDataConfigResponse.class));
        IBattleDataConfigResponse.Companion.getClass();
        this.selfConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AE4.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleDataConfigResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleDataConfigResponse.Companion.getClass();
        this.selfConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AE4.LIZIZ, null);
        getDataNode().initWith(reader, C0AE4.LIZJ);
    }
}
