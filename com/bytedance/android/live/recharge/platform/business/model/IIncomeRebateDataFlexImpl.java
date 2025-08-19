package com.bytedance.android.live.recharge.platform.business.model;

import X.C07WH;
import X.C21177317nM;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IIncomeRebateDataFlexImpl extends FlexModelBase<IIncomeRebateData> implements IIncomeRebateData, C07WH {
    public final long giftAmount;
    public final long leftAmount;
    public final long rebateLimit;

    public IIncomeRebateDataFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IIncomeRebateData.class));
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.IIncomeRebateData
    public long getGiftAmount() {
        FlexDataNode dataNode = getDataNode();
        IIncomeRebateData.Companion.getClass();
        return ((Long) dataNode.get(C21177317nM.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.IIncomeRebateData
    public long getLeftAmount() {
        FlexDataNode dataNode = getDataNode();
        IIncomeRebateData.Companion.getClass();
        return ((Long) dataNode.get(C21177317nM.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.IIncomeRebateData
    public long getRebateLimit() {
        FlexDataNode dataNode = getDataNode();
        IIncomeRebateData.Companion.getClass();
        return ((Long) dataNode.get(C21177317nM.LIZIZ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IIncomeRebateDataFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IIncomeRebateData.Companion.getClass();
        dataNode.initWith(reader, C21177317nM.LJ);
    }
}
