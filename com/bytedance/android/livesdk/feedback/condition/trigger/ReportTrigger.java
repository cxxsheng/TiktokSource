package com.bytedance.android.livesdk.feedback.condition.trigger;

import X.C0ZS3;
import X.C1637570sbg;
import X.C1954907eS;
import X.C945080aal;
import Y.AConsumerS109S0100000_22;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.feedback.condition.trigger.base.TriggerId;
import com.bytedance.android.livesdk.rxbus.RxBus;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ReportTrigger extends C0ZS3<Object> {
    public final TriggerId c = TriggerId.REPORT;

    @Override // X.C0ZS4
    public final TriggerId getId() {
        return this.c;
    }

    @Override // X.C0ZS3, X.C0ZS4
    public final void startObserve() {
        super.startObserve();
        Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(C1954907eS.class);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableLIZIZ.compose(new C945080aal()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 201), 85));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        LIZIZ(disposableSubscribe);
    }
}
