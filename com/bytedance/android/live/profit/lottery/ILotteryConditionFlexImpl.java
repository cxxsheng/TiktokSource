package com.bytedance.android.live.profit.lottery;

import X.C07WH;
import X.C21199117qs;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class ILotteryConditionFlexImpl extends FlexModelBase<ILotteryCondition> implements ILotteryCondition, C07WH {
    public final long conditionId;
    public final String content;
    public final String description;
    public final long giftCount;
    public final long giftId;
    public final String giftName;
    public final long minFansLevel;
    public final long needDiamondCount;
    public final int status;
    public final int type;

    public ILotteryConditionFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILotteryCondition.class));
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryCondition
    public long getConditionId() {
        FlexDataNode dataNode = getDataNode();
        ILotteryCondition.Companion.getClass();
        return ((Long) dataNode.get(C21199117qs.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryCondition
    public String getContent() {
        FlexDataNode dataNode = getDataNode();
        ILotteryCondition.Companion.getClass();
        return (String) dataNode.get(C21199117qs.LIZLLL, "");
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryCondition
    public String getDescription() {
        FlexDataNode dataNode = getDataNode();
        ILotteryCondition.Companion.getClass();
        return (String) dataNode.get(C21199117qs.LJFF, "");
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryCondition
    public long getGiftCount() {
        FlexDataNode dataNode = getDataNode();
        ILotteryCondition.Companion.getClass();
        return ((Long) dataNode.get(C21199117qs.LJII, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryCondition
    public long getGiftId() {
        FlexDataNode dataNode = getDataNode();
        ILotteryCondition.Companion.getClass();
        return ((Long) dataNode.get(C21199117qs.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryCondition
    public String getGiftName() {
        FlexDataNode dataNode = getDataNode();
        ILotteryCondition.Companion.getClass();
        return (String) dataNode.get(C21199117qs.LJIIIIZZ, "");
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryCondition
    public long getMinFansLevel() {
        FlexDataNode dataNode = getDataNode();
        ILotteryCondition.Companion.getClass();
        return ((Long) dataNode.get(C21199117qs.LJIIJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryCondition
    public long getNeedDiamondCount() {
        FlexDataNode dataNode = getDataNode();
        ILotteryCondition.Companion.getClass();
        return ((Long) dataNode.get(C21199117qs.LJIIIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryCondition
    public int getStatus() {
        FlexDataNode dataNode = getDataNode();
        ILotteryCondition.Companion.getClass();
        return ((Integer) dataNode.get(C21199117qs.LJ, 0)).intValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryCondition
    public int getType() {
        FlexDataNode dataNode = getDataNode();
        ILotteryCondition.Companion.getClass();
        return ((Integer) dataNode.get(C21199117qs.LIZJ, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILotteryConditionFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILotteryCondition.Companion.getClass();
        dataNode.initWith(reader, C21199117qs.LJIIJJI);
    }
}
