package com.bytedance.android.live.incentive.balance.gemstone;

import X.C07WH;
import X.C21189317pI;
import com.bytedance.android.live.incentive.balance.gemstone.MyIncomeResponse;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class MyIncomeResponse_BalanceFlexImpl extends FlexModelBase<MyIncomeResponse.Balance> implements MyIncomeResponse.Balance, C07WH {
    public final long amount;
    public final String desc;
    public final int type;

    public MyIncomeResponse_BalanceFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(MyIncomeResponse.Balance.class));
    }

    @Override // com.bytedance.android.live.incentive.balance.gemstone.MyIncomeResponse.Balance
    public long getAmount() {
        FlexDataNode dataNode = getDataNode();
        MyIncomeResponse.Balance.Companion.getClass();
        return ((Long) dataNode.get(C21189317pI.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.incentive.balance.gemstone.MyIncomeResponse.Balance
    public String getDesc() {
        FlexDataNode dataNode = getDataNode();
        MyIncomeResponse.Balance.Companion.getClass();
        return (String) dataNode.get(C21189317pI.LIZLLL, "");
    }

    @Override // com.bytedance.android.live.incentive.balance.gemstone.MyIncomeResponse.Balance
    public int getType() {
        FlexDataNode dataNode = getDataNode();
        MyIncomeResponse.Balance.Companion.getClass();
        return ((Integer) dataNode.get(C21189317pI.LIZIZ, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MyIncomeResponse_BalanceFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        MyIncomeResponse.Balance.Companion.getClass();
        dataNode.initWith(reader, C21189317pI.LJ);
    }
}
