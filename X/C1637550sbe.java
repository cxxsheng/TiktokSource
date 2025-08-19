package X;

import android.os.Handler;
import android.os.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0sbe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1637550sbe extends Scheduler {
    public final Handler a;
    public final boolean b;

    @Override // io.reactivex.Scheduler
    public final AbstractC1633840sVf createWorker() {
        final Handler handler = this.a;
        final boolean z = this.b;
        return new AbstractC1633840sVf(handler, z) { // from class: X.0sbf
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
                        Handler handler2 = this.a;
                        RunnableC1637540sbd runnableC1637540sbd = new RunnableC1637540sbd(handler2, runnable);
                        Message messageObtain = Message.obtain(handler2, runnableC1637540sbd);
                        messageObtain.obj = this;
                        if (this.b) {
                            messageObtain.setAsynchronous(true);
                        }
                        this.a.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
                        if (this.c) {
                            QmiHandler.removeCallbacks2(this.a, runnableC1637540sbd);
                            return EmptyDisposable.INSTANCE;
                        }
                        return runnableC1637540sbd;
                    }
                    throw new NullPointerException("unit == null");
                }
                throw new NullPointerException("run == null");
            }
        };
    }

    public C1637550sbe(TransmitHandler transmitHandler, boolean z) {
        this.a = transmitHandler;
        this.b = z;
    }

    @Override // io.reactivex.Scheduler
    public final Disposable scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) {
        if (runnable != null) {
            if (timeUnit != null) {
                ObjectHelper.requireNonNull(runnable, "run is null");
                Handler handler = this.a;
                RunnableC1637540sbd runnableC1637540sbd = new RunnableC1637540sbd(handler, runnable);
                Message messageObtain = Message.obtain(handler, runnableC1637540sbd);
                if (this.b) {
                    messageObtain.setAsynchronous(true);
                }
                this.a.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
                return runnableC1637540sbd;
            }
            throw new NullPointerException("unit == null");
        }
        throw new NullPointerException("run == null");
    }
}
