package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message;

import X.AbstractC1457100nub;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AutoDismissCountDownTimer extends MessageCountDownTimer {
    public long LIZLLL;

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageCountDownTimer
    public final void LIZJ() {
        this.LIZIZ.clear();
    }

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageCountDownTimer
    public final void LIZIZ() {
        this.LIZIZ.clear();
        RxUtilKt.LIZIZ(Observable.timer(this.LIZLLL, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 21), 27)), this.LIZIZ);
    }

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageCountDownTimer
    public final void LIZ(long j) {
        this.LIZLLL = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoDismissCountDownTimer(AbstractC1457100nub lifecycle) {
        super(lifecycle);
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.LIZLLL = 5000L;
    }
}
