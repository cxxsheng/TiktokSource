package X;

import bolts.Continuation;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.CancellationException;

/* renamed from: X.0zIY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class RunnableC1894790zIY implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1894860zIf a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ Continuation c;
    public final /* synthetic */ Task d;

    @Override // java.lang.Runnable
    public final void run() {
        C1894860zIf c1894860zIf = this.a;
        if (c1894860zIf != null && c1894860zIf.LIZ()) {
            this.b.LIZ();
            return;
        }
        try {
            Task task = (Task) this.c.then(this.d);
            if (task == null) {
                this.b.LIZJ(null);
            } else {
                task.continueWith(new Continuation<TContinuationResult, Void>() { // from class: X.0zIZ
                    @Override // bolts.Continuation
                    public final Void then(Task task2) {
                        C1894860zIf c1894860zIf2 = this.a.a;
                        if (c1894860zIf2 != null && c1894860zIf2.LIZ()) {
                            this.a.b.LIZ();
                            return null;
                        }
                        if (task2.isCancelled()) {
                            this.a.b.LIZ();
                            return null;
                        }
                        if (task2.isFaulted()) {
                            this.a.b.LIZIZ(task2.getError());
                            return null;
                        }
                        this.a.b.LIZJ(task2.getResult());
                        return null;
                    }
                });
            }
        } catch (CancellationException unused) {
            this.b.LIZ();
        } catch (Exception e) {
            this.b.LIZIZ(e);
        }
    }

    public RunnableC1894790zIY(C1894860zIf c1894860zIf, TaskCompletionSource taskCompletionSource, Continuation continuation, Task task) {
        this.a = c1894860zIf;
        this.b = taskCompletionSource;
        this.c = continuation;
        this.d = task;
    }
}
