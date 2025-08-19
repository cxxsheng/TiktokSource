package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01be, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC408701be implements Runnable {
    public CallbackRunnable _d_p;
    public final List<Runnable> a;

    @Override // java.lang.Runnable
    public final void run() {
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RunnableC408701be(List<? extends Runnable> queue) {
        Intrinsics.checkNotNullParameter(queue, "queue");
        this.a = queue;
    }
}
