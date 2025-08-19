package com.bytedance.android.live.recharge.platform.business.model.exchange;

import X.C07WH;
import X.C21186617or;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IExchangeResultRevenueInfoFlexImpl extends FlexModelBase<IExchangeResultRevenueInfo> implements IExchangeResultRevenueInfo, C07WH {
    public final long dailyTaskReward;
    public final long firstTaskReward;
    public final boolean isDailyGiftTaskFinish;
    public final boolean isFirstGiftTaskFinish;

    public IExchangeResultRevenueInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IExchangeResultRevenueInfo.class));
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.exchange.IExchangeResultRevenueInfo
    public long getDailyTaskReward() {
        FlexDataNode dataNode = getDataNode();
        IExchangeResultRevenueInfo.Companion.getClass();
        return ((Long) dataNode.get(C21186617or.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.exchange.IExchangeResultRevenueInfo
    public long getFirstTaskReward() {
        FlexDataNode dataNode = getDataNode();
        IExchangeResultRevenueInfo.Companion.getClass();
        return ((Long) dataNode.get(C21186617or.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.exchange.IExchangeResultRevenueInfo
    public boolean isDailyGiftTaskFinish() {
        FlexDataNode dataNode = getDataNode();
        IExchangeResultRevenueInfo.Companion.getClass();
        return ((Boolean) dataNode.get(C21186617or.LIZJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.exchange.IExchangeResultRevenueInfo
    public boolean isFirstGiftTaskFinish() {
        FlexDataNode dataNode = getDataNode();
        IExchangeResultRevenueInfo.Companion.getClass();
        return ((Boolean) dataNode.get(C21186617or.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IExchangeResultRevenueInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IExchangeResultRevenueInfo.Companion.getClass();
        dataNode.initWith(reader, C21186617or.LJFF);
    }
}
