package com.bytedance.android.live.recharge.platform.business.model.income;

import X.C07WH;
import X.C21177417nN;
import com.bytedance.android.live.recharge.platform.business.model.IIncomeRebateData;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IIncomeBalanceInfoDyFlexImpl extends FlexModelBase<IIncomeBalanceInfoDy> implements IIncomeBalanceInfoDy, C07WH {
    public final long cashBalance;
    public final long equivalentCashValue;
    public final long goldBalance;
    public final long maxCash;
    public final long maxGoldCount;
    public final IIncomeRebateData rebateData;
    public NullableCachedModelProperty<IIncomeRebateData> rebateDataDelegate;

    @Override // com.bytedance.android.live.recharge.platform.business.model.income.IIncomeBalanceInfoDy
    public IIncomeRebateData getRebateData() {
        return this.rebateDataDelegate.getValue();
    }

    public IIncomeBalanceInfoDyFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IIncomeBalanceInfoDy.class));
        IIncomeBalanceInfoDy.Companion.getClass();
        this.rebateDataDelegate = new NullableCachedModelProperty<>(getDataNode(), C21177417nN.LIZIZ, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.income.IIncomeBalanceInfoDy
    public long getCashBalance() {
        FlexDataNode dataNode = getDataNode();
        IIncomeBalanceInfoDy.Companion.getClass();
        return ((Long) dataNode.get(C21177417nN.LJFF, -1L)).longValue();
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.income.IIncomeBalanceInfoDy
    public long getEquivalentCashValue() {
        FlexDataNode dataNode = getDataNode();
        IIncomeBalanceInfoDy.Companion.getClass();
        return ((Long) dataNode.get(C21177417nN.LJ, -1L)).longValue();
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.income.IIncomeBalanceInfoDy
    public long getGoldBalance() {
        FlexDataNode dataNode = getDataNode();
        IIncomeBalanceInfoDy.Companion.getClass();
        return ((Long) dataNode.get(C21177417nN.LIZLLL, -1L)).longValue();
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.income.IIncomeBalanceInfoDy
    public long getMaxCash() {
        FlexDataNode dataNode = getDataNode();
        IIncomeBalanceInfoDy.Companion.getClass();
        return ((Long) dataNode.get(C21177417nN.LJI, -1L)).longValue();
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.income.IIncomeBalanceInfoDy
    public long getMaxGoldCount() {
        FlexDataNode dataNode = getDataNode();
        IIncomeBalanceInfoDy.Companion.getClass();
        return ((Long) dataNode.get(C21177417nN.LIZJ, -1L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IIncomeBalanceInfoDyFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IIncomeBalanceInfoDy.Companion.getClass();
        this.rebateDataDelegate = new NullableCachedModelProperty<>(getDataNode(), C21177417nN.LIZIZ, null);
        getDataNode().initWith(reader, C21177417nN.LJII);
    }
}
