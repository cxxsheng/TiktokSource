package com.bytedance.android.live.profit.lottery;

import X.C1758800vlD;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes39.dex */
public /* synthetic */ class LotteryRepository$onStart$2$2 extends FunctionReferenceImpl implements Function1<C1758800vlD, Unit> {
    public LotteryRepository$onStart$2$2(Object obj) {
        super(1, obj, LotteryRepository.class, "onLotteryParticipateSuccessEvent", "onLotteryParticipateSuccessEvent(Lcom/bytedance/android/live/profit/lottery/LotteryParticipateSuccessInfo;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C1758800vlD c1758800vlD) throws JSONException {
        invoke2(c1758800vlD);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C1758800vlD p0) throws JSONException {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((LotteryRepository) this.receiver).onLotteryParticipateSuccessEvent(p0);
    }
}
