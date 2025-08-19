package com.bytedance.android.live.recharge.platform.business.model.exchange;

import X.C07WH;
import X.C0A7L;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IIncomeExchangeDataDyFlexImpl extends FlexModelBase<IIncomeExchangeDataDy> implements IIncomeExchangeDataDy, C07WH {
    public final String orderId;
    public final long rebateAmountProp;

    public IIncomeExchangeDataDyFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IIncomeExchangeDataDy.class));
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.exchange.IIncomeExchangeDataDy, X.InterfaceC21194117q4
    public String getOrderId() {
        FlexDataNode dataNode = getDataNode();
        IIncomeExchangeDataDy.Companion.getClass();
        return (String) dataNode.get(C0A7L.LIZJ, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.exchange.IIncomeExchangeDataDy
    public long getRebateAmountProp() {
        FlexDataNode dataNode = getDataNode();
        IIncomeExchangeDataDy.Companion.getClass();
        return ((Long) dataNode.get(C0A7L.LIZIZ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IIncomeExchangeDataDyFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IIncomeExchangeDataDy.Companion.getClass();
        dataNode.initWith(reader, C0A7L.LIZLLL);
    }
}
