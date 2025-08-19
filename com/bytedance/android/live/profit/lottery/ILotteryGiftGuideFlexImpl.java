package com.bytedance.android.live.profit.lottery;

import X.C07WH;
import X.C21081217Ux;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class ILotteryGiftGuideFlexImpl extends FlexModelBase<ILotteryGiftGuide> implements ILotteryGiftGuide, C07WH {
    public final long giftDiamondCount;
    public final long giftId;
    public final String giftName;

    public ILotteryGiftGuideFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILotteryGiftGuide.class));
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryGiftGuide
    public long getGiftDiamondCount() {
        FlexDataNode dataNode = getDataNode();
        ILotteryGiftGuide.Companion.getClass();
        return ((Long) dataNode.get(C21081217Ux.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryGiftGuide
    public long getGiftId() {
        FlexDataNode dataNode = getDataNode();
        ILotteryGiftGuide.Companion.getClass();
        return ((Long) dataNode.get(C21081217Ux.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryGiftGuide
    public String getGiftName() {
        FlexDataNode dataNode = getDataNode();
        ILotteryGiftGuide.Companion.getClass();
        return (String) dataNode.get(C21081217Ux.LIZLLL, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILotteryGiftGuideFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILotteryGiftGuide.Companion.getClass();
        dataNode.initWith(reader, C21081217Ux.LJ);
    }
}
