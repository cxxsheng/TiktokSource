package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0sVf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1633840sVf implements Disposable {
    public abstract Disposable LIZJ(Runnable runnable, long j, TimeUnit timeUnit);

    public final long LIZ(TimeUnit timeUnit) {
        return timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
    }

    public Disposable LIZIZ(Runnable runnable) {
        return LIZJ(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    public final Disposable LIZLLL(final Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        final SequentialDisposable sequentialDisposable2 = new SequentialDisposable(sequentialDisposable);
        ObjectHelper.requireNonNull(runnable, "run is null");
        final long nanos = timeUnit.toNanos(j2);
        final long jLIZ = LIZ(TimeUnit.NANOSECONDS);
        final long nanos2 = jLIZ + timeUnit.toNanos(j);
        Disposable disposableLIZJ = LIZJ(new Runnable(nanos2, runnable, jLIZ, sequentialDisposable2, nanos) { // from class: X.0sVe
            public CallbackRunnable _d_p;
            public final Runnable a;
            public final SequentialDisposable b;
            public final long c;
            public long d;
            public long e;
            public long f;

            /* JADX WARN: Removed duplicated region for block: B:11:0x0041  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r13 = this;
                    java.lang.Runnable r0 = r13.a
                    r0.run()
                    io.reactivex.internal.disposables.SequentialDisposable r0 = r13.b
                    boolean r0 = r0.isDisposed()
                    if (r0 != 0) goto L40
                    X.0sVf r0 = r13.g
                    java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.NANOSECONDS
                    long r4 = r0.LIZ(r8)
                    long r11 = io.reactivex.Scheduler.CLOCK_DRIFT_TOLERANCE_NANOSECONDS
                    long r6 = r4 + r11
                    long r1 = r13.e
                    int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
                    r9 = 1
                    if (r0 < 0) goto L41
                    long r6 = r13.c
                    long r1 = r1 + r6
                    long r1 = r1 + r11
                    int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                    if (r0 >= 0) goto L41
                    long r2 = r13.f
                    long r0 = r13.d
                    long r0 = r0 + r9
                    r13.d = r0
                    long r0 = r0 * r6
                    long r2 = r2 + r0
                L32:
                    r13.e = r4
                    long r2 = r2 - r4
                    io.reactivex.internal.disposables.SequentialDisposable r1 = r13.b
                    X.0sVf r0 = r13.g
                    io.reactivex.disposables.Disposable r0 = r0.LIZJ(r13, r2, r8)
                    r1.replace(r0)
                L40:
                    return
                L41:
                    long r6 = r13.c
                    long r2 = r4 + r6
                    long r0 = r13.d
                    long r0 = r0 + r9
                    r13.d = r0
                    long r6 = r6 * r0
                    long r0 = r2 - r6
                    r13.f = r0
                    goto L32
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1633830sVe.run():void");
            }

            {
                this.a = runnable;
                this.b = sequentialDisposable2;
                this.c = nanos;
                this.e = jLIZ;
                this.f = nanos2;
            }
        }, j, timeUnit);
        if (disposableLIZJ == EmptyDisposable.INSTANCE) {
            return disposableLIZJ;
        }
        sequentialDisposable.replace(disposableLIZJ);
        return sequentialDisposable2;
    }
}
