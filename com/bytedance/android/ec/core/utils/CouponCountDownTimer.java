package com.bytedance.android.ec.core.utils;

import com.bytedance.android.ec.core.utils.SecKillCountDownTimer;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CouponCountDownTimer {
    public static final Lazy<CouponCountDownTimer> LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS303S0000000_7.get$arr$(BalanceExecutionNormalLow.ID));
    public int LIZ;
    public SecKillCountDownTimer LIZIZ;

    public final void LIZIZ() {
        this.LIZ = 0;
        SecKillCountDownTimer secKillCountDownTimer = this.LIZIZ;
        if (secKillCountDownTimer != null) {
            secKillCountDownTimer.cancel();
        }
        this.LIZIZ = null;
        ECLogService.INSTANCE.tag("CouponCountDownTimer").d("stopCountDown");
    }

    public final void LIZ(long j, long j2, SecKillCountDownTimer.CountDownTimerListener listener, long j3) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LIZ == 0) {
            LIZIZ();
            this.LIZ++;
            SecKillCountDownTimer secKillCountDownTimer = new SecKillCountDownTimer(TimeUnit.SECONDS.toMillis(j2 - j), j3, listener);
            this.LIZIZ = secKillCountDownTimer;
            secKillCountDownTimer.start();
        } else {
            SecKillCountDownTimer secKillCountDownTimer2 = this.LIZIZ;
            if (secKillCountDownTimer2 != null && listener != secKillCountDownTimer2.getCountDownTimerListener() && !secKillCountDownTimer2.getCountDownTimerListeners().contains(listener)) {
                this.LIZ++;
                secKillCountDownTimer2.addCountDownTimerListener(listener);
            }
        }
        ECLogService.INSTANCE.tag("CouponCountDownTimer").d("startCountDown");
    }
}
