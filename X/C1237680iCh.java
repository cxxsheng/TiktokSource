package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iCh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1237680iCh {
    public final ThreadPoolExecutor LIZ;
    public final int LIZIZ;
    public final List<CallableC1232880i4x> LIZJ;
    public CallableC1232880i4x LIZLLL;

    public final void LIZJ() {
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            if (((ArrayList) this.LIZJ).size() > 1 && this.LIZ.getQueue().size() == 0 && this.LIZ.getActiveCount() == 0) {
                List<Future<Unit>> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                synchronized (this.LIZ) {
                    if (this.LIZ.getQueue().size() == 0 && this.LIZ.getActiveCount() == 0) {
                        try {
                            ArrayList arrayList = new ArrayList();
                            do {
                                arrayList.add(it.next());
                                it.remove();
                            } while (it.hasNext());
                            listEmptyList = LIZIZ(arrayList);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.op.parallel.ParallelNodeViewTaskAssembler", "waitUntilFinish", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                }
                if (true ^ listEmptyList.isEmpty()) {
                    int size = listEmptyList.size();
                    for (int i = 0; i < size; i++) {
                        Future<Unit> future = listEmptyList.get(i);
                        if (!future.isDone()) {
                            try {
                                future.get();
                            } catch (CancellationException e) {
                                CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.op.parallel.ParallelNodeViewTaskAssembler", "wait", "java/util/concurrent/CancellationException", ProfileManager.VERSION);
                            } catch (ExecutionException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.lo.tempo2.op.parallel.ParallelNodeViewTaskAssembler", "wait", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                            }
                        }
                    }
                    return;
                }
            }
            Iterator it2 = ((ArrayList) ((CallableC1232880i4x) it.next()).b).iterator();
            while (it2.hasNext()) {
                ((Runnable) it2.next()).run();
            }
            it.remove();
        }
    }

    public final void LIZ(RunnableC1870300yf3 task) {
        Intrinsics.checkNotNullParameter(task, "task");
        CallableC1232880i4x callableC1232880i4x = this.LIZLLL;
        if (callableC1232880i4x == null) {
            callableC1232880i4x = new CallableC1232880i4x(this, Math.max(1, this.LIZIZ));
            this.LIZLLL = callableC1232880i4x;
            ((ArrayList) this.LIZJ).add(callableC1232880i4x);
        }
        if (((ArrayList) callableC1232880i4x.b).size() >= callableC1232880i4x.a || !((ArrayList) callableC1232880i4x.b).add(task)) {
            this.LIZLLL = null;
            LIZ(task);
        }
    }

    public final List<Future<Unit>> LIZIZ(Collection<? extends Callable<Unit>> tasks) {
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        ArrayList arrayList = (ArrayList) tasks;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        try {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                FutureTask futureTask = new FutureTask((Callable) it.next());
                arrayList2.add(futureTask);
                this.LIZ.execute(futureTask);
            }
            return arrayList2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.op.parallel.ParallelNodeViewTaskAssembler", "invokeAll", "java/lang/Throwable", ProfileManager.VERSION);
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                ((Future) arrayList2.get(i)).cancel(true);
            }
            throw th;
        }
    }

    public C1237680iCh(TransmitThreadPoolExecutor executor, String name, int i) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = executor;
        this.LIZIZ = i;
        this.LIZJ = new ArrayList();
        new AtomicInteger(0);
    }
}
