package com.bytedance.android.live.profit.lottery;

import X.C07WH;
import com.bytedance.android.live.profit.lottery.IGetLotteryInfoResult;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IGetLotteryInfoResultFlexImpl extends FlexModelBase<IGetLotteryInfoResult> implements IGetLotteryInfoResult, C07WH {
    public final ILotteryInfo lotteryInfo;
    public NullableCachedModelProperty<ILotteryInfo> lotteryInfoDelegate;

    @Override // com.bytedance.android.live.profit.lottery.IGetLotteryInfoResult
    public ILotteryInfo getLotteryInfo() {
        return this.lotteryInfoDelegate.getValue();
    }

    public IGetLotteryInfoResultFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IGetLotteryInfoResult.class));
        IGetLotteryInfoResult.Companion.getClass();
        this.lotteryInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), IGetLotteryInfoResult.Companion.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IGetLotteryInfoResultFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IGetLotteryInfoResult.Companion.getClass();
        this.lotteryInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), IGetLotteryInfoResult.Companion.LIZIZ, null);
        getDataNode().initWith(reader, IGetLotteryInfoResult.Companion.LIZJ);
    }
}
