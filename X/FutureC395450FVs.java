package X;

import android.os.Handler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FVs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class FutureC395450FVs<T> implements Future<T>, Runnable {
    public CallbackRunnable _d_p;
    public final Callable<T> a;
    public final Handler b;
    public T c;
    public boolean d;

    @Override // java.util.concurrent.Future
    public final T get() {
        return this.c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.d;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        if (this.c != null) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c = this.a.call();
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        if (!isDone() && !this.d) {
            this.d = true;
            QmiHandler.removeCallbacks2(this.b, this);
            return true;
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final T get(long j, TimeUnit timeUnit) {
        return this.c;
    }

    public FutureC395450FVs(TransmitHandler handler, Callable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.a = task;
        this.b = handler;
    }
}
