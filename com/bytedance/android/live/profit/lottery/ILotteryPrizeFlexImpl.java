package com.bytedance.android.live.profit.lottery;

import X.C07WH;
import X.C21195017qD;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class ILotteryPrizeFlexImpl extends FlexModelBase<ILotteryPrize> implements ILotteryPrize, C07WH {
    public final String image;
    public final String name;
    public final String prizeDescription;
    public final long prizeId;
    public final int type;

    public ILotteryPrizeFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILotteryPrize.class));
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryPrize
    public String getImage() {
        FlexDataNode dataNode = getDataNode();
        ILotteryPrize.Companion.getClass();
        return (String) dataNode.get(C21195017qD.LJ, "");
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryPrize
    public String getName() {
        FlexDataNode dataNode = getDataNode();
        ILotteryPrize.Companion.getClass();
        return (String) dataNode.get(C21195017qD.LIZLLL, "");
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryPrize
    public String getPrizeDescription() {
        FlexDataNode dataNode = getDataNode();
        ILotteryPrize.Companion.getClass();
        return (String) dataNode.get(C21195017qD.LJFF, "");
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryPrize
    public long getPrizeId() {
        FlexDataNode dataNode = getDataNode();
        ILotteryPrize.Companion.getClass();
        return ((Long) dataNode.get(C21195017qD.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryPrize
    public int getType() {
        FlexDataNode dataNode = getDataNode();
        ILotteryPrize.Companion.getClass();
        return ((Integer) dataNode.get(C21195017qD.LIZJ, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILotteryPrizeFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILotteryPrize.Companion.getClass();
        dataNode.initWith(reader, C21195017qD.LJI);
    }
}
