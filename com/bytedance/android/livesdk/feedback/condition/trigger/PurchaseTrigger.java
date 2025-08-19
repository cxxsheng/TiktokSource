package com.bytedance.android.livesdk.feedback.condition.trigger;

import X.AbstractC903970ZRo;
import X.C0ZS0;
import X.C1637570sbg;
import X.C945080aal;
import Y.AConsumerS109S0100000_22;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.feedback.condition.trigger.base.TriggerId;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PurchaseTrigger extends AbstractC903970ZRo {
    public final TriggerId c = TriggerId.PURCHASE;

    @Override // X.C0ZS4
    public final TriggerId getId() {
        return this.c;
    }

    @Override // X.C0ZS3, X.C0ZS4
    public final void startObserve() {
        super.startObserve();
        Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(C0ZS0.class);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableLIZIZ.compose(new C945080aal()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, CameraPositionSearchWaitTime.DEFAULT), 84));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        LIZIZ(disposableSubscribe);
    }
}
