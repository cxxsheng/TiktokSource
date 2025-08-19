package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message;

import X.AbstractC1443570nYm;
import X.AbstractC1457100nub;
import X.C1452940nnt;
import X.C1457080nuZ;
import X.InterfaceC1162704Zy;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.event.BroadcastPauseEvent;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class TimeFormatCountDownTimer extends MessageCountDownTimer {
    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageCountDownTimer
    public final void LIZJ() {
        this.LIZIZ.clear();
    }

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageCountDownTimer
    public final void LIZIZ() {
        InterfaceC1162704Zy<BroadcastPauseEvent> interfaceC1162704ZyGl1;
        Observable<AbstractC1443570nYm<BroadcastPauseEvent>> observableOnValueChanged;
        Disposable disposableSubscribe;
        this.LIZIZ.clear();
        C1457080nuZ c1457080nuZLIZ = C1452940nnt.LIZ();
        if (c1457080nuZLIZ != null && (interfaceC1162704ZyGl1 = c1457080nuZLIZ.gl1()) != null && (observableOnValueChanged = interfaceC1162704ZyGl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 25), 27))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.LIZIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimeFormatCountDownTimer(AbstractC1457100nub lifecycle) {
        super(lifecycle);
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
    }
}
