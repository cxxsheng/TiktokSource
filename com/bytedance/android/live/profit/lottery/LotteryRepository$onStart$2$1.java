package com.bytedance.android.live.profit.lottery;

import X.AbstractC21079817Uj;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes39.dex */
public /* synthetic */ class LotteryRepository$onStart$2$1 extends FunctionReferenceImpl implements Function1<AbstractC21079817Uj, Unit> {
    public LotteryRepository$onStart$2$1(Object obj) {
        super(1, obj, LotteryRepository.class, "onLotteryEvent", "onLotteryEvent(Lcom/bytedance/android/live/profit/lottery/LotteryIMDataSource$LocalLotteryEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AbstractC21079817Uj abstractC21079817Uj) throws JSONException {
        invoke2(abstractC21079817Uj);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AbstractC21079817Uj p0) throws JSONException {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((LotteryRepository) this.receiver).onLotteryEvent(p0);
    }
}
