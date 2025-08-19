package com.bytedance.android.live.profit.scoreboard.dto;

import X.C07WH;
import com.bytedance.android.live.profit.scoreboard.dto.GetCounterConfigResponse;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class GetCounterConfigResponseFlexImpl extends FlexModelBase<GetCounterConfigResponse> implements GetCounterConfigResponse, C07WH {
    public final CounterConfig config;
    public NullableCachedModelProperty<CounterConfig> configDelegate;

    @Override // com.bytedance.android.live.profit.scoreboard.dto.GetCounterConfigResponse
    public CounterConfig getConfig() {
        return this.configDelegate.getValue();
    }

    public GetCounterConfigResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(GetCounterConfigResponse.class));
        GetCounterConfigResponse.Companion.getClass();
        this.configDelegate = new NullableCachedModelProperty<>(getDataNode(), GetCounterConfigResponse.Companion.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetCounterConfigResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        GetCounterConfigResponse.Companion.getClass();
        this.configDelegate = new NullableCachedModelProperty<>(getDataNode(), GetCounterConfigResponse.Companion.LIZIZ, null);
        getDataNode().initWith(reader, GetCounterConfigResponse.Companion.LIZJ);
    }
}
