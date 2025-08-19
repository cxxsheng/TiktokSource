package X;

import android.os.CountDownTimer;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.14tt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20453414tt {
    public final Function1<Long, Unit> LIZ;
    public final CountDownTimerC20454314u2 LIZIZ;
    public final TransmitHandler LIZJ;
    public final RunnableC20453614tv LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.14tv] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.14u2] */
    public C20453414tt(final long j, long j2, Function1<? super Long, Unit> function1) {
        this.LIZ = function1;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PendantCountDownTimer_<init>_handler");
        this.LIZJ = transmitHandler;
        this.LIZLLL = new Runnable() { // from class: X.14tv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CountDownTimerC20454314u2 countDownTimerC20454314u2 = this.a.LIZIZ;
                if (countDownTimerC20454314u2 != null) {
                    CallbackContextCarrier.captureAndSet(countDownTimerC20454314u2);
                    countDownTimerC20454314u2.start();
                }
            }
        };
        this.LIZIZ = new CountDownTimer(j) { // from class: X.14u2
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                CallbackContextCarrier.restore(CallbackContextCarrier.replay(this._async_context));
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j3) {
                Function1<Long, Unit> function12 = this.LIZ.LIZ;
                if (function12 != null) {
                    function12.invoke(Long.valueOf(j3));
                }
            }
        };
    }
}
