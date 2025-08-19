package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gR7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1169740gR7<T> implements InterfaceCallableC1169830gRG<T>, InterfaceC1169760gR9, InterfaceC1169970gRU, InterfaceC1169750gR8 {
    public C1168910gPm a;
    public Future<T> b;
    public boolean c;
    public final List<AbstractC1169740gR7<?>> d = new ArrayList();

    @Override // X.InterfaceCallableC1169830gRG
    public final void LJ() {
    }

    public abstract T LJFF();

    @Override // java.util.concurrent.Callable
    public final T call() {
        return LJFF();
    }

    @Override // X.InterfaceCallableC1169830gRG
    public final boolean isDone() {
        if (this.c) {
            return true;
        }
        Future<T> future = this.b;
        if (future != null && future.isDone()) {
            return true;
        }
        return false;
    }

    public final Object LIZLLL() throws ExecutionException, InterruptedException, TimeoutException {
        T t2;
        Future<T> future;
        try {
            future = this.b;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.tas.AbsTask", "gres", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (future != null) {
            t2 = future.get(0L, TimeUnit.MILLISECONDS);
        } else {
            t2 = null;
        }
        if (t2 == null) {
            return null;
        }
        this.c = true;
        this.b = null;
        return t2;
    }

    @Override // X.InterfaceC1169760gR9
    public final boolean cancel() {
        Future<T> future = this.b;
        if (future == null || future.isCancelled() || future.isDone() || !future.cancel(true)) {
            return false;
        }
        List<AbstractC1169740gR7<?>> list = this.d;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<AbstractC1169740gR7<?>> it = list.iterator();
            while (it.hasNext()) {
                if (!it.next().cancel()) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // X.InterfaceC1169750gR8
    public final void LIZ(C1168910gPm taskContext) {
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        this.a = taskContext;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1169970gRU
    public final void LIZJ(Future<?> future) {
        Intrinsics.checkNotNullParameter(future, "future");
        this.b = future;
    }
}
