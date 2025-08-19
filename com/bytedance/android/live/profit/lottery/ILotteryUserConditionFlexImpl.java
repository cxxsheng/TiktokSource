package com.bytedance.android.live.profit.lottery;

import X.C07WH;
import X.C17V7;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class ILotteryUserConditionFlexImpl extends FlexModelBase<ILotteryUserCondition> implements ILotteryUserCondition, C07WH {
    public final long fansLevel;
    public final boolean fansclubStatusActive;
    public final boolean hasActivated;
    public final boolean hasCommand;
    public final boolean hasFollow;
    public final boolean hasGift;
    public final boolean hasHelpWish;
    public final boolean hasShared;
    public final boolean isFansclubMember;
    public final boolean isSubscribeMember;
    public final boolean isWatching;

    public ILotteryUserConditionFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILotteryUserCondition.class));
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryUserCondition
    public long getFansLevel() {
        FlexDataNode dataNode = getDataNode();
        ILotteryUserCondition.Companion.getClass();
        return ((Long) dataNode.get(C17V7.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryUserCondition
    public boolean getFansclubStatusActive() {
        FlexDataNode dataNode = getDataNode();
        ILotteryUserCondition.Companion.getClass();
        return ((Boolean) dataNode.get(C17V7.LJII, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryUserCondition
    public boolean getHasActivated() {
        FlexDataNode dataNode = getDataNode();
        ILotteryUserCondition.Companion.getClass();
        return ((Boolean) dataNode.get(C17V7.LJIIJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryUserCondition
    public boolean getHasCommand() {
        FlexDataNode dataNode = getDataNode();
        ILotteryUserCondition.Companion.getClass();
        return ((Boolean) dataNode.get(C17V7.LIZJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryUserCondition
    public boolean getHasFollow() {
        FlexDataNode dataNode = getDataNode();
        ILotteryUserCondition.Companion.getClass();
        return ((Boolean) dataNode.get(C17V7.LIZLLL, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryUserCondition
    public boolean getHasGift() {
        FlexDataNode dataNode = getDataNode();
        ILotteryUserCondition.Companion.getClass();
        return ((Boolean) dataNode.get(C17V7.LJFF, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryUserCondition
    public boolean getHasHelpWish() {
        FlexDataNode dataNode = getDataNode();
        ILotteryUserCondition.Companion.getClass();
        return ((Boolean) dataNode.get(C17V7.LJIIIZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryUserCondition
    public boolean getHasShared() {
        FlexDataNode dataNode = getDataNode();
        ILotteryUserCondition.Companion.getClass();
        return ((Boolean) dataNode.get(C17V7.LJIIIIZZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryUserCondition
    public boolean isFansclubMember() {
        FlexDataNode dataNode = getDataNode();
        ILotteryUserCondition.Companion.getClass();
        return ((Boolean) dataNode.get(C17V7.LJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryUserCondition
    public boolean isSubscribeMember() {
        FlexDataNode dataNode = getDataNode();
        ILotteryUserCondition.Companion.getClass();
        return ((Boolean) dataNode.get(C17V7.LJIIJJI, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryUserCondition
    public boolean isWatching() {
        FlexDataNode dataNode = getDataNode();
        ILotteryUserCondition.Companion.getClass();
        return ((Boolean) dataNode.get(C17V7.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILotteryUserConditionFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILotteryUserCondition.Companion.getClass();
        dataNode.initWith(reader, C17V7.LJIIL);
    }
}
