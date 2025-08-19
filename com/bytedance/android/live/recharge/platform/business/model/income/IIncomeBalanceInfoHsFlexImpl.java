package com.bytedance.android.live.recharge.platform.business.model.income;

import X.C07WH;
import X.C21178017nT;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IIncomeBalanceInfoHsFlexImpl extends FlexModelBase<IIncomeBalanceInfoHs> implements IIncomeBalanceInfoHs, C07WH {
    public final long cashBalance;
    public final String flameTitle;
    public final long maxCash;

    public IIncomeBalanceInfoHsFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IIncomeBalanceInfoHs.class));
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.income.IIncomeBalanceInfoHs
    public long getCashBalance() {
        FlexDataNode dataNode = getDataNode();
        IIncomeBalanceInfoHs.Companion.getClass();
        return ((Long) dataNode.get(C21178017nT.LIZJ, -1L)).longValue();
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.income.IIncomeBalanceInfoHs
    public String getFlameTitle() {
        FlexDataNode dataNode = getDataNode();
        IIncomeBalanceInfoHs.Companion.getClass();
        return (String) dataNode.get(C21178017nT.LIZIZ, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.income.IIncomeBalanceInfoHs
    public long getMaxCash() {
        FlexDataNode dataNode = getDataNode();
        IIncomeBalanceInfoHs.Companion.getClass();
        return ((Long) dataNode.get(C21178017nT.LIZLLL, -1L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IIncomeBalanceInfoHsFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IIncomeBalanceInfoHs.Companion.getClass();
        dataNode.initWith(reader, C21178017nT.LJ);
    }
}
