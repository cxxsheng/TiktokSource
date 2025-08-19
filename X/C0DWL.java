package X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DWL, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DWL {
    public static final TransmitHandler LIZ;
    public static final C1634310sWQ LIZIZ;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0sWQ] */
    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SmartHandlerSchedulerKt_<clinit>_MAIN_HANDLER");
        final TransmitHandler transmitHandler2 = transmitHandler;
        LIZ = transmitHandler2;
        LIZIZ = new Scheduler(transmitHandler2) { // from class: X.0sWQ
            public final Handler a;
            public final boolean b;

            @Override // io.reactivex.Scheduler
            public final AbstractC1633840sVf createWorker() {
                final Handler handler = this.a;
                final boolean z = this.b;
                return new AbstractC1633840sVf(handler, z) { // from class: X.0sWR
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
                        Intrinsics.checkNotNullParameter(handler, "handler");
                        this.a = handler;
                        this.b = z;
                    }

                    @Override // X.AbstractC1633840sVf
                    public final Disposable LIZJ(Runnable rawRunnable, long j, TimeUnit unit) {
                        boolean z2;
                        Intrinsics.checkNotNullParameter(rawRunnable, "rawRunnable");
                        Intrinsics.checkNotNullParameter(unit, "unit");
                        if (this.c) {
                            EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
                            Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed()");
                            return emptyDisposable;
                        }
                        ObjectHelper.requireNonNull(rawRunnable, "run is null");
                        TransmitHandler transmitHandler3 = C0DWL.LIZ;
                        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        RunnableC1281660jLd runnableC1281660jLd = new RunnableC1281660jLd(this.a, rawRunnable, z2);
                        if (z2) {
                            runnableC1281660jLd.run();
                            return runnableC1281660jLd;
                        }
                        Message messageObtain = Message.obtain(this.a, runnableC1281660jLd);
                        messageObtain.obj = this;
                        if (this.b) {
                            messageObtain.setAsynchronous(true);
                        }
                        this.a.sendMessageDelayed(messageObtain, unit.toMillis(j));
                        if (this.c) {
                            QmiHandler.removeCallbacks2(this.a, runnableC1281660jLd);
                            EmptyDisposable emptyDisposable2 = EmptyDisposable.INSTANCE;
                            Intrinsics.checkNotNullExpressionValue(emptyDisposable2, "disposed()");
                            return emptyDisposable2;
                        }
                        return runnableC1281660jLd;
                    }
                };
            }

            {
                Intrinsics.checkNotNullParameter(transmitHandler2, "handler");
                this.a = transmitHandler2;
                this.b = false;
            }

            @Override // io.reactivex.Scheduler
            public final Disposable scheduleDirect(Runnable rawRunnable, long j, TimeUnit unit) {
                boolean z;
                Intrinsics.checkNotNullParameter(rawRunnable, "rawRunnable");
                Intrinsics.checkNotNullParameter(unit, "unit");
                ObjectHelper.requireNonNull(rawRunnable, "run is null");
                TransmitHandler transmitHandler3 = C0DWL.LIZ;
                if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                    z = true;
                } else {
                    z = false;
                }
                RunnableC1281660jLd runnableC1281660jLd = new RunnableC1281660jLd(this.a, rawRunnable, z);
                if (z) {
                    runnableC1281660jLd.run();
                    return runnableC1281660jLd;
                }
                this.a.postDelayed(runnableC1281660jLd, unit.toMillis(j));
                return runnableC1281660jLd;
            }
        };
    }
}
