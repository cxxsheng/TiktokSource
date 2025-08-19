package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TTa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC751470TTa implements Runnable {
    public CallbackRunnable _d_p;
    public final Runnable a;
    public final Function0<Unit> b;

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.a.run();
        } finally {
            this.b.invoke();
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof RunnableC751470TTa) && Intrinsics.areEqual(((RunnableC751470TTa) obj).a, this.a)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public RunnableC751470TTa(Runnable task, Function0<Unit> scheduleNext) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(scheduleNext, "scheduleNext");
        this.a = task;
        this.b = scheduleNext;
    }
}
