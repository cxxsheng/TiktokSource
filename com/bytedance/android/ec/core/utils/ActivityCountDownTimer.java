package com.bytedance.android.ec.core.utils;

import com.bytedance.android.ec.core.utils.SecKillCountDownTimer;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ActivityCountDownTimer {
    public static final Companion Companion = new Companion();
    public static final Lazy<ActivityCountDownTimer> instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<ActivityCountDownTimer>() { // from class: com.bytedance.android.ec.core.utils.ActivityCountDownTimer$Companion$instance$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ActivityCountDownTimer invoke() {
            return new ActivityCountDownTimer();
        }
    });
    public int listenerStartNum;
    public SecKillCountDownTimer mCountDownTimer;

    public final int getListenerStartNum() {
        return this.listenerStartNum;
    }

    public final void pauseCountDown() {
        SecKillCountDownTimer secKillCountDownTimer = this.mCountDownTimer;
        if (secKillCountDownTimer != null) {
            secKillCountDownTimer.pause();
        }
    }

    public final void resumeCountDown() {
        SecKillCountDownTimer secKillCountDownTimer = this.mCountDownTimer;
        if (secKillCountDownTimer != null) {
            secKillCountDownTimer.resume();
        }
    }

    public static final class Companion {
        public final ActivityCountDownTimer getInstance() {
            return ActivityCountDownTimer.instance$delegate.getValue();
        }
    }

    public final void stopCountDown() {
        this.listenerStartNum = 0;
        SecKillCountDownTimer secKillCountDownTimer = this.mCountDownTimer;
        if (secKillCountDownTimer != null) {
            secKillCountDownTimer.cancel();
        }
        this.mCountDownTimer = null;
    }

    public final void setListenerStartNum(int i) {
        this.listenerStartNum = i;
    }

    public final void startCountDown(long j, long j2, SecKillCountDownTimer.CountDownTimerListener listener, Long l) {
        long millis;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.listenerStartNum == 0) {
            stopCountDown();
            this.listenerStartNum++;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            long millis2 = timeUnit.toMillis(j2 - j);
            if (l != null) {
                millis = l.longValue();
            } else {
                millis = timeUnit.toMillis(1L);
            }
            SecKillCountDownTimer secKillCountDownTimer = new SecKillCountDownTimer(millis2, millis, listener);
            this.mCountDownTimer = secKillCountDownTimer;
            secKillCountDownTimer.start();
            return;
        }
        SecKillCountDownTimer secKillCountDownTimer2 = this.mCountDownTimer;
        if (secKillCountDownTimer2 == null || listener == secKillCountDownTimer2.getCountDownTimerListener() || secKillCountDownTimer2.getCountDownTimerListeners().contains(listener)) {
            return;
        }
        this.listenerStartNum++;
        secKillCountDownTimer2.addCountDownTimerListener(listener);
    }
}
