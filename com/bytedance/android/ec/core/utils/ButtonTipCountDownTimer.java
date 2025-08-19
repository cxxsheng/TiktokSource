package com.bytedance.android.ec.core.utils;

import com.bytedance.android.ec.core.utils.SecKillCountDownTimer;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ButtonTipCountDownTimer {
    public static final Companion Companion = new Companion();
    public static final Lazy<ButtonTipCountDownTimer> LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS303S0000000_7.get$arr$(159));
    public int LIZ;
    public SecKillCountDownTimer LIZIZ;

    public final int getListenerStartNum() {
        return this.LIZ;
    }

    public final void pauseCountDown() {
        SecKillCountDownTimer secKillCountDownTimer = this.LIZIZ;
        if (secKillCountDownTimer != null) {
            secKillCountDownTimer.pause();
        }
    }

    public final void resumeCountDown() {
        SecKillCountDownTimer secKillCountDownTimer = this.LIZIZ;
        if (secKillCountDownTimer != null) {
            secKillCountDownTimer.resume();
        }
    }

    public static final class Companion {
        public final ButtonTipCountDownTimer getINSTANCE() {
            return ButtonTipCountDownTimer.LIZJ.getValue();
        }
    }

    public final void stopCountDown() {
        this.LIZ = 0;
        SecKillCountDownTimer secKillCountDownTimer = this.LIZIZ;
        if (secKillCountDownTimer != null) {
            secKillCountDownTimer.cancel();
        }
        this.LIZIZ = null;
    }

    public final void setListenerStartNum(int i) {
        this.LIZ = i;
    }

    public final void startCountDown(long j, long j2, SecKillCountDownTimer.CountDownTimerListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LIZ == 0) {
            stopCountDown();
            this.LIZ++;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            SecKillCountDownTimer secKillCountDownTimer = new SecKillCountDownTimer(timeUnit.toMillis(j2 - j), timeUnit.toMillis(1L), listener);
            this.LIZIZ = secKillCountDownTimer;
            secKillCountDownTimer.start();
            return;
        }
        SecKillCountDownTimer secKillCountDownTimer2 = this.LIZIZ;
        if (secKillCountDownTimer2 == null || listener == secKillCountDownTimer2.getCountDownTimerListener() || secKillCountDownTimer2.getCountDownTimerListeners().contains(listener)) {
            return;
        }
        this.LIZ++;
        secKillCountDownTimer2.addCountDownTimerListener(listener);
    }
}
