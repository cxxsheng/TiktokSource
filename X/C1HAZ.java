package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import rx.internal.schedulers.ScheduledAction;

/* renamed from: X.1HAZ, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HAZ extends C1HAL implements Runnable {
    public CallbackRunnable _d_p;
    public final Executor a;
    public final ScheduledExecutorService e;
    public final ConcurrentLinkedQueue<ScheduledAction> c = new ConcurrentLinkedQueue<>();
    public final AtomicInteger d = new AtomicInteger();
    public final C2356191H5a b = new C2356191H5a();

    @Override // X.InterfaceC2356081H4p
    public final boolean isUnsubscribed() {
        return this.b.b;
    }

    @Override // X.InterfaceC2356081H4p
    public final void unsubscribe() throws Throwable {
        this.b.unsubscribe();
        this.c.clear();
    }

    @Override // java.lang.Runnable
    public final void run() {
        while (!this.b.b) {
            ScheduledAction scheduledActionPoll = this.c.poll();
            if (scheduledActionPoll == null) {
                return;
            }
            if (!scheduledActionPoll.isUnsubscribed()) {
                if (!this.b.b) {
                    scheduledActionPoll.run();
                } else {
                    this.c.clear();
                    return;
                }
            }
            if (this.d.decrementAndGet() == 0) {
                return;
            }
        }
        this.c.clear();
    }

    public C1HAZ(Executor executor) {
        ScheduledExecutorService scheduledExecutorService;
        this.a = executor;
        ScheduledExecutorService[] scheduledExecutorServiceArr = C2357521HAd.d.a.get();
        if (scheduledExecutorServiceArr == C2357521HAd.b) {
            scheduledExecutorService = C2357521HAd.c;
        } else {
            int i = C2357521HAd.e + 1;
            i = i >= scheduledExecutorServiceArr.length ? 0 : i;
            C2357521HAd.e = i;
            scheduledExecutorService = scheduledExecutorServiceArr[i];
        }
        this.e = scheduledExecutorService;
    }

    @Override // X.C1HAL
    public final InterfaceC2356081H4p LIZIZ(C1H48 c1h48) {
        if (this.b.b) {
            return C2357671HAs.LIZ;
        }
        C2356161H4x.LIZJ(c1h48);
        ScheduledAction scheduledAction = new ScheduledAction(c1h48, this.b);
        this.b.LIZ(scheduledAction);
        this.c.offer(scheduledAction);
        if (this.d.getAndIncrement() == 0) {
            try {
                this.a.execute(this);
                return scheduledAction;
            } catch (RejectedExecutionException e) {
                this.b.LIZIZ(scheduledAction);
                this.d.decrementAndGet();
                C2356161H4x.LIZ(e);
                throw e;
            }
        }
        return scheduledAction;
    }

    @Override // X.C1HAL
    public final InterfaceC2356081H4p LIZJ(final C1H48 c1h48, long j, TimeUnit timeUnit) {
        if (j <= 0) {
            return LIZIZ(c1h48);
        }
        if (this.b.b) {
            return C2357671HAs.LIZ;
        }
        C2356161H4x.LIZJ(c1h48);
        C1H9Y c1h9y = new C1H9Y();
        final C1H9Y c1h9y2 = new C1H9Y();
        c1h9y2.LIZ(c1h9y);
        this.b.LIZ(c1h9y2);
        final C1H9X c1h9x = new C1H9X(new C1H48() { // from class: X.1HAl
            @Override // X.C1H48
            public final void call() {
                this.b.b.LIZIZ(c1h9y2);
            }
        });
        ScheduledAction scheduledAction = new ScheduledAction(new C1H48() { // from class: X.1HAj
            @Override // X.C1H48
            public final void call() {
                if (c1h9y2.isUnsubscribed()) {
                    return;
                }
                InterfaceC2356081H4p interfaceC2356081H4pLIZIZ = this.d.LIZIZ(c1h48);
                c1h9y2.LIZ(interfaceC2356081H4pLIZIZ);
                if (interfaceC2356081H4pLIZIZ.getClass() == ScheduledAction.class) {
                    ((ScheduledAction) interfaceC2356081H4pLIZIZ).add(c1h9x);
                }
            }
        });
        c1h9y.LIZ(scheduledAction);
        try {
            scheduledAction.add(this.e.schedule(scheduledAction, j, timeUnit));
            return c1h9x;
        } catch (RejectedExecutionException e) {
            C2356161H4x.LIZ(e);
            throw e;
        }
    }
}
