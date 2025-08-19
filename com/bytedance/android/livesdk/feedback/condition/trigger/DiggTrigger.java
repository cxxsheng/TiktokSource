package com.bytedance.android.livesdk.feedback.condition.trigger;

import X.AbstractC903970ZRo;
import X.C04YG;
import X.C1637570sbg;
import X.C1709406fx;
import X.C1709906g2;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import Y.AConsumerS109S0100000_22;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.feedback.condition.trigger.base.TriggerId;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class DiggTrigger extends AbstractC903970ZRo {
    public final TriggerId c = TriggerId.DIGG;

    @Override // X.C0ZS4
    public final TriggerId getId() {
        return this.c;
    }

    public final void LJI() {
        InterfaceC1162204Zt<Long> interfaceC1162204ZtZk1;
        Observable<Long> observableOnValueChanged;
        Disposable disposableSubscribe;
        C1709906g2.k.getClass();
        C1709906g2 c1709906g2LIZ = C1709406fx.LIZ();
        if (c1709906g2LIZ != null && (interfaceC1162204ZtZk1 = c1709906g2LIZ.Zk1()) != null && (observableOnValueChanged = interfaceC1162204ZtZk1.onValueChanged()) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = observableOnValueChanged.compose(new C945080aal());
            if (observableCompose != 0 && (disposableSubscribe = observableCompose.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 197), 82))) != null) {
                LIZIZ(disposableSubscribe);
            }
        }
    }

    @Override // X.C0ZS3, X.C0ZS4
    public final void startObserve() {
        InterfaceC1162704Zy<Room> interactionDataPrepared;
        super.startObserve();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interactionDataPrepared = roomContextLIZLLL.getInteractionDataPrepared()) != null) {
            if (interactionDataPrepared.getValue() != null) {
                LJI();
                return;
            }
            Disposable disposableSubscribe = interactionDataPrepared.onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 198), 82));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            LIZIZ(disposableSubscribe);
        }
    }
}
