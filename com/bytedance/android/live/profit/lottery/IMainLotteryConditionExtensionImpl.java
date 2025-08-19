package com.bytedance.android.live.profit.lottery;

import X.C07WH;
import X.C21194717qA;
import X.C21248617yr;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IMainLotteryConditionExtensionImpl extends ModelExtensionBase<ILotteryCondition, IMainLotteryCondition> implements IMainLotteryCondition, C07WH {
    public final String bizInfo;
    public final String remarks;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMainLotteryConditionExtensionImpl(ILotteryCondition flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryCondition
    public final long getConditionId() {
        return getFlexInstance().getConditionId();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryCondition
    public final String getContent() {
        return getFlexInstance().getContent();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryCondition
    public final String getDescription() {
        return getFlexInstance().getDescription();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryCondition
    public final long getGiftCount() {
        return getFlexInstance().getGiftCount();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryCondition
    public final long getGiftId() {
        return getFlexInstance().getGiftId();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryCondition
    public final String getGiftName() {
        return getFlexInstance().getGiftName();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryCondition
    public final long getMinFansLevel() {
        return getFlexInstance().getMinFansLevel();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryCondition
    public final long getNeedDiamondCount() {
        return getFlexInstance().getNeedDiamondCount();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryCondition
    public final int getStatus() {
        return getFlexInstance().getStatus();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryCondition
    public final int getType() {
        return getFlexInstance().getType();
    }

    public IMainLotteryConditionExtensionImpl() {
        this((ILotteryCondition) ((FlexModel) C21248617yr.LIZLLL(ILotteryCondition.class)));
    }

    @Override // com.bytedance.android.live.profit.lottery.IMainLotteryCondition
    public String getBizInfo() {
        FlexDataNode dataNode = getDataNode();
        IMainLotteryCondition.Companion.getClass();
        return (String) dataNode.get(C21194717qA.LIZJ, "");
    }

    @Override // com.bytedance.android.live.profit.lottery.IMainLotteryCondition
    public String getRemarks() {
        FlexDataNode dataNode = getDataNode();
        IMainLotteryCondition.Companion.getClass();
        return (String) dataNode.get(C21194717qA.LIZIZ, "");
    }
}
