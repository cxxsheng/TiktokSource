package X;

import Y.AConsumerS191S0000000_39;
import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.TimeUnit;

/* renamed from: X.11hm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19613911hm {
    public static final AConsumerS191S0000000_39 LIZ;
    public static final AConsumerS191S0000000_39 LIZIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RxUtil_<clinit>");
        final TransmitHandler transmitHandler2 = transmitHandler;
        new Scheduler(transmitHandler2) { // from class: X.0sbj
            public final Handler a;
            public final boolean b = false;

            @Override // io.reactivex.Scheduler
            public final AbstractC1633840sVf createWorker() {
                return new AbstractC1633840sVf(this.a, this.b) { // from class: X.0sbi
                    public final Handler a;
                    public final boolean b;
                    public volatile boolean c;

                    @Override // io.reactivex.disposables.Disposable
                    public final boolean isDisposed() {
                        return this.c;
                    }

                    @Override // io.reactivex.disposables.Disposable
                    public final void dispose() {
                        this.c = true;
                        QmiHandler.removeCallbacksAndMessages2(this.a, this);
                    }

                    {
                        this.a = handler;
                        this.b = z;
                    }

                    @Override // X.AbstractC1633840sVf
                    public final Disposable LIZJ(Runnable runnable, long j, TimeUnit timeUnit) {
                        if (runnable != null) {
                            if (timeUnit != null) {
                                if (this.c) {
                                    return EmptyDisposable.INSTANCE;
                                }
                                ObjectHelper.requireNonNull(runnable, "run is null");
                                Handler handler = this.a;
                                C0MDC c0mdc = new C0MDC(handler, runnable);
                                Message messageObtain = Message.obtain(handler, c0mdc);
                                messageObtain.obj = this;
                                if (this.b) {
                                    messageObtain.setAsynchronous(true);
                                }
                                if (j <= 0) {
                                    this.a.sendMessageAtTime(messageObtain, 5L);
                                } else {
                                    this.a.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
                                }
                                if (this.c) {
                                    QmiHandler.removeCallbacks2(this.a, c0mdc);
                                    return EmptyDisposable.INSTANCE;
                                }
                                return c0mdc;
                            }
                            throw new NullPointerException("unit == null");
                        }
                        throw new NullPointerException("run == null");
                    }
                };
            }

            {
                this.a = transmitHandler2;
            }

            @Override // io.reactivex.Scheduler
            public final Disposable scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) {
                if (runnable != null) {
                    if (timeUnit != null) {
                        ObjectHelper.requireNonNull(runnable, "run is null");
                        Handler handler = this.a;
                        C0MDC c0mdc = new C0MDC(handler, runnable);
                        handler.postDelayed(c0mdc, timeUnit.toMillis(j));
                        return c0mdc;
                    }
                    throw new NullPointerException("unit == null");
                }
                throw new NullPointerException("run == null");
            }
        };
        LIZ = new AConsumerS191S0000000_39(0);
        LIZIZ = new AConsumerS191S0000000_39(1);
    }
}
