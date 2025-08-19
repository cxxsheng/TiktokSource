package X;

import Y.ACallableS414S0100000_27;
import bolts.Task;
import com.ss.android.ugc.aweme.store.TaskRecord;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0i3a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class RunnableC1232030i3a implements Runnable {
    public CallbackRunnable _d_p;
    public final TaskRecord a;

    @Override // java.lang.Runnable
    public final void run() {
        Task.callInBackground(new ACallableS414S0100000_27(this, 39));
    }

    public RunnableC1232030i3a(TaskRecord taskRecord) {
        this.a = taskRecord;
    }
}
