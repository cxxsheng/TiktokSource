package com.bytedance.android.live.incentive.balance.gemstone;

import X.C07WH;
import X.C21189217pH;
import com.bytedance.android.live.incentive.balance.gemstone.MyIncomeResponse;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class MyIncomeResponseFlexImpl extends FlexModelBase<MyIncomeResponse> implements MyIncomeResponse, C07WH {
    public final List<MyIncomeResponse.Balance> balances;

    public MyIncomeResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(MyIncomeResponse.class));
    }

    @Override // com.bytedance.android.live.incentive.balance.gemstone.MyIncomeResponse
    public List<MyIncomeResponse.Balance> getBalances() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        MyIncomeResponse.Companion.getClass();
        return (List) dataNode.get(C21189217pH.LIZIZ, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MyIncomeResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        MyIncomeResponse.Companion.getClass();
        dataNode.initWith(reader, C21189217pH.LIZJ);
    }
}
