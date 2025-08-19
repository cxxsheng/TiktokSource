package com.bytedance.android.live.profit.lottery;

import X.C07WH;
import com.bytedance.android.live.profit.lottery.ICheckUserRightResult;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class ICheckUserRightResultFlexImpl extends FlexModelBase<ICheckUserRightResult> implements ICheckUserRightResult, C07WH {
    public final long candidateUserNum;
    public final List<ICandidateUser> candidateUsers;
    public final ILotteryGiftGuide giftGuide;
    public CachedModelProperty<ILotteryGiftGuide> giftGuideDelegate;
    public final boolean hasWishGift;
    public final boolean hitBlackList;
    public final ILotteryInfo lotteryInfo;
    public NullableCachedModelProperty<ILotteryInfo> lotteryInfoDelegate;
    public final ILotteryUserCondition userCondition;
    public NullableCachedModelProperty<ILotteryUserCondition> userConditionDelegate;
    public final ILotteryLuckyUser userLuckyInfo;
    public NullableCachedModelProperty<ILotteryLuckyUser> userLuckyInfoDelegate;

    @Override // com.bytedance.android.live.profit.lottery.ICheckUserRightResult
    public ILotteryGiftGuide getGiftGuide() {
        return this.giftGuideDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ICheckUserRightResult
    public ILotteryInfo getLotteryInfo() {
        return this.lotteryInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ICheckUserRightResult
    public ILotteryUserCondition getUserCondition() {
        return this.userConditionDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ICheckUserRightResult
    public ILotteryLuckyUser getUserLuckyInfo() {
        return this.userLuckyInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ICheckUserRightResult
    public long getCandidateUserNum() {
        FlexDataNode dataNode = getDataNode();
        ICheckUserRightResult.Companion.getClass();
        return ((Long) dataNode.get(ICheckUserRightResult.Companion.LJFF, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ICheckUserRightResult
    public List<ICandidateUser> getCandidateUsers() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ICheckUserRightResult.Companion.getClass();
        return (List) dataNode.get(ICheckUserRightResult.Companion.LIZLLL, arrayList);
    }

    @Override // com.bytedance.android.live.profit.lottery.ICheckUserRightResult
    public boolean getHasWishGift() {
        FlexDataNode dataNode = getDataNode();
        ICheckUserRightResult.Companion.getClass();
        return ((Boolean) dataNode.get(ICheckUserRightResult.Companion.LJIIIIZZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ICheckUserRightResult
    public boolean getHitBlackList() {
        FlexDataNode dataNode = getDataNode();
        ICheckUserRightResult.Companion.getClass();
        return ((Boolean) dataNode.get(ICheckUserRightResult.Companion.LJ, Boolean.FALSE)).booleanValue();
    }

    public ICheckUserRightResultFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ICheckUserRightResult.class));
        ICheckUserRightResult.Companion.getClass();
        this.userConditionDelegate = new NullableCachedModelProperty<>(getDataNode(), ICheckUserRightResult.Companion.LIZIZ, null);
        this.lotteryInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), ICheckUserRightResult.Companion.LIZJ, null);
        this.userLuckyInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), ICheckUserRightResult.Companion.LJI, null);
        this.giftGuideDelegate = new CachedModelProperty<>(getDataNode(), ICheckUserRightResult.Companion.LJII, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ICheckUserRightResultFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ICheckUserRightResult.Companion.getClass();
        this.userConditionDelegate = new NullableCachedModelProperty<>(getDataNode(), ICheckUserRightResult.Companion.LIZIZ, null);
        this.lotteryInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), ICheckUserRightResult.Companion.LIZJ, null);
        this.userLuckyInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), ICheckUserRightResult.Companion.LJI, null);
        this.giftGuideDelegate = new CachedModelProperty<>(getDataNode(), ICheckUserRightResult.Companion.LJII, null);
        getDataNode().initWith(reader, ICheckUserRightResult.Companion.LJIIIZ);
    }
}
