package com.bytedance.android.live.recharge;

import X.C07WH;
import X.C09WS;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IWalletInfoFlexImpl extends FlexModelBase<IWalletInfo> implements IWalletInfo, C07WH {
    public long diamond;
    public long money;

    public IWalletInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IWalletInfo.class));
    }

    @Override // com.bytedance.android.live.recharge.IWalletInfo
    public long getDiamond() {
        FlexDataNode dataNode = getDataNode();
        IWalletInfo.Companion.getClass();
        return ((Long) dataNode.get(C09WS.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.recharge.IWalletInfo
    public long getMoney() {
        FlexDataNode dataNode = getDataNode();
        IWalletInfo.Companion.getClass();
        return ((Long) dataNode.get(C09WS.LIZJ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IWalletInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IWalletInfo.Companion.getClass();
        dataNode.initWith(reader, C09WS.LIZLLL);
    }

    @Override // com.bytedance.android.live.recharge.IWalletInfo
    public void setDiamond(long j) {
        FlexDataNode dataNode = getDataNode();
        IWalletInfo.Companion.getClass();
        dataNode.set(C09WS.LIZIZ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.recharge.IWalletInfo
    public void setMoney(long j) {
        FlexDataNode dataNode = getDataNode();
        IWalletInfo.Companion.getClass();
        dataNode.set(C09WS.LIZJ, Long.valueOf(j));
    }
}
