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

/* renamed from: X.0i86, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1234830i86 {
    public static final C1634740sX7 LIZ;

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0sX7] */
    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AndroidSchedulers2$MainHolder_<clinit>");
        final TransmitHandler transmitHandler2 = transmitHandler;
        LIZ = new Scheduler(transmitHandler2) { // from class: X.0sX7
            public final Handler a;
            public final boolean b;
            public final boolean c;

            @Override // io.reactivex.Scheduler
            public final AbstractC1633840sVf createWorker() {
                final Handler handler = this.a;
                final boolean z = this.b;
                final boolean z2 = this.c;
                return new AbstractC1633840sVf(handler, z, z2) { // from class: X.0sX6
                    public final Handler a;
                    public final boolean b;
                    public final boolean c;
                    public volatile boolean d;

                    @Override // io.reactivex.disposables.Disposable
                    public final boolean isDisposed() {
                        return this.d;
                    }

                    @Override // io.reactivex.disposables.Disposable
                    public final void dispose() {
                        this.d = true;
                        QmiHandler.removeCallbacksAndMessages2(this.a, this);
                    }

                    {
                        Intrinsics.checkNotNullParameter(handler, "handler");
                        this.a = handler;
                        this.b = z;
                        this.c = z2;
                    }

                    @Override // X.AbstractC1633840sVf
                    public final Disposable LIZJ(Runnable run, long j, TimeUnit unit) {
                        Intrinsics.checkNotNullParameter(run, "run");
                        Intrinsics.checkNotNullParameter(unit, "unit");
                        if (this.d) {
                            EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
                            Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed()");
                            return emptyDisposable;
                        }
                        ObjectHelper.requireNonNull(run, "run is null");
                        if (Intrinsics.areEqual(Looper.myLooper(), this.a.getLooper()) && this.c) {
                            run.run();
                            EmptyDisposable emptyDisposable2 = EmptyDisposable.INSTANCE;
                            Intrinsics.checkNotNullExpressionValue(emptyDisposable2, "disposed()");
                            return emptyDisposable2;
                        }
                        C0MAU c0mau = new C0MAU(this.a, run);
                        Message messageObtain = Message.obtain(this.a, c0mau);
                        messageObtain.obj = this;
                        if (this.b) {
                            messageObtain.setAsynchronous(true);
                        }
                        this.a.sendMessageDelayed(messageObtain, unit.toMillis(j));
                        if (this.d) {
                            QmiHandler.removeCallbacks2(this.a, c0mau);
                            EmptyDisposable emptyDisposable3 = EmptyDisposable.INSTANCE;
                            Intrinsics.checkNotNullExpressionValue(emptyDisposable3, "disposed()");
                            return emptyDisposable3;
                        }
                        return c0mau;
                    }
                };
            }

            {
                Intrinsics.checkNotNullParameter(transmitHandler2, "handler");
                this.a = transmitHandler2;
                this.b = false;
                this.c = true;
            }

            @Override // io.reactivex.Scheduler
            public final Disposable scheduleDirect(Runnable run, long j, TimeUnit unit) {
                Intrinsics.checkNotNullParameter(run, "run");
                Intrinsics.checkNotNullParameter(unit, "unit");
                ObjectHelper.requireNonNull(run, "run is null");
                if (Intrinsics.areEqual(Looper.myLooper(), this.a.getLooper()) && this.c) {
                    run.run();
                    EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed()");
                    return emptyDisposable;
                }
                C0MAU c0mau = new C0MAU(this.a, run);
                Message messageObtain = Message.obtain(this.a, c0mau);
                if (this.b) {
                    messageObtain.setAsynchronous(true);
                }
                this.a.sendMessageDelayed(messageObtain, unit.toMillis(j));
                return c0mau;
            }
        };
    }
}
