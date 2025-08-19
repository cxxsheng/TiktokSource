package com.bytedance.android.live.profit.scoreboard.dto;

import X.C07WH;
import com.bytedance.android.live.profit.scoreboard.dto.GetCounterInfoResponse;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class GetCounterInfoResponseFlexImpl extends FlexModelBase<GetCounterInfoResponse> implements GetCounterInfoResponse, C07WH {
    public final CounterInfo counterInfo;
    public NullableCachedModelProperty<CounterInfo> counterInfoDelegate;

    @Override // com.bytedance.android.live.profit.scoreboard.dto.GetCounterInfoResponse
    public CounterInfo getCounterInfo() {
        return this.counterInfoDelegate.getValue();
    }

    public GetCounterInfoResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(GetCounterInfoResponse.class));
        GetCounterInfoResponse.Companion.getClass();
        this.counterInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), GetCounterInfoResponse.Companion.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetCounterInfoResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        GetCounterInfoResponse.Companion.getClass();
        this.counterInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), GetCounterInfoResponse.Companion.LIZIZ, null);
        getDataNode().initWith(reader, GetCounterInfoResponse.Companion.LIZJ);
    }
}
