package bolts;

import X.C1894820zIb;
import X.C1894840zId;
import X.C1894860zIf;
import X.C438660H1x;
import X.C438670H1y;
import X.InterfaceC1098300eZt;
import X.RunnableC1894790zIY;
import Y.AContinuationS298S0200000_9;
import Y.AContinuationS317S0200000_37;
import Y.AContinuationS74S0400000_37;
import bolts.AggregateException;
import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.task.RunnableTrick;
import com.ss.android.ugc.nimbleworker.task.RunnableTrickTaskImpl;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes32.dex */
public class Task<TResult> {
    public static final ExecutorService BACKGROUND_EXECUTOR;
    public static final Executor IMMEDIATE_EXECUTOR;
    public static Task<?> TASK_CANCELLED;
    public static Task<Boolean> TASK_FALSE;
    public static Task<?> TASK_NULL;
    public static Task<Boolean> TASK_TRUE;
    public static final Executor UI_THREAD_EXECUTOR;
    public static volatile InterfaceC1098300eZt unobservedExceptionHandler;
    public boolean cancelled;
    public boolean complete;
    public Exception error;
    public boolean errorHasBeenObserved;
    public TResult result;
    public C1894840zId unobservedErrorNotifier;
    public final Object lock = new Object();
    public List<Continuation<TResult, Void>> continuations = new ArrayList();

    public class p extends TaskCompletionSource<TResult> {
    }

    public static InterfaceC1098300eZt getUnobservedExceptionHandler() {
        return null;
    }

    public static void setUnobservedExceptionHandler(InterfaceC1098300eZt interfaceC1098300eZt) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <TOut> Task<TOut> cast() {
        return this;
    }

    public static <TResult> Task<TResult> cancelled() {
        return (Task<TResult>) TASK_CANCELLED;
    }

    public static <TResult> Task<TResult>.p create() {
        new Task();
        return new p();
    }

    public TResult getResult() {
        TResult tresult;
        synchronized (this.lock) {
            tresult = this.result;
        }
        return tresult;
    }

    public boolean isCancelled() {
        boolean z;
        synchronized (this.lock) {
            z = this.cancelled;
        }
        return z;
    }

    public boolean isCompleted() {
        boolean z;
        synchronized (this.lock) {
            z = this.complete;
        }
        return z;
    }

    public Task<Void> makeVoid() {
        return continueWithTask(new Continuation<TResult, Task<Void>>() { // from class: X.0zIW
            @Override // bolts.Continuation
            public final Task<Void> then(Task task) {
                if (task.isCancelled()) {
                    return Task.cancelled();
                }
                if (task.isFaulted()) {
                    return Task.forError(task.getError());
                }
                return Task.forResult(null);
            }
        });
    }

    public Task() {
    }

    public Exception getError() {
        Exception exc;
        synchronized (this.lock) {
            exc = this.error;
            if (exc != null) {
                this.errorHasBeenObserved = true;
                C1894840zId c1894840zId = this.unobservedErrorNotifier;
                if (c1894840zId != null) {
                    c1894840zId.getClass();
                    this.unobservedErrorNotifier = null;
                }
            }
        }
        return exc;
    }

    public boolean isFaulted() {
        boolean z;
        synchronized (this.lock) {
            if (getError() != null) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public boolean trySetCancelled() {
        synchronized (this.lock) {
            if (this.complete) {
                return false;
            }
            this.complete = true;
            this.cancelled = true;
            this.lock.notifyAll();
            runContinuations();
            return true;
        }
    }

    static {
        C438660H1x c438660H1x = C438660H1x.LIZLLL;
        BACKGROUND_EXECUTOR = ThreadPoolHelper.getDefaultExecutor();
        IMMEDIATE_EXECUTOR = C438660H1x.LIZLLL.LIZJ;
        UI_THREAD_EXECUTOR = C438670H1y.LIZIZ.LIZ;
        TASK_NULL = new Task<>((Object) null);
        TASK_TRUE = new Task<>(Boolean.TRUE);
        TASK_FALSE = new Task<>(Boolean.FALSE);
        TASK_CANCELLED = new Task<>(true);
    }

    private void runContinuations() {
        synchronized (this.lock) {
            Iterator<Continuation<TResult, Void>> it = this.continuations.iterator();
            while (it.hasNext()) {
                try {
                    it.next().then(this);
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception e2) {
                    throw new RuntimeException(e2);
                }
            }
            this.continuations = null;
        }
    }

    public void waitForCompletion() {
        synchronized (this.lock) {
            if (!isCompleted()) {
                this.lock.wait();
            }
        }
    }

    public static <TResult> Task<TResult> call(Callable<TResult> callable) {
        return call(callable, IMMEDIATE_EXECUTOR, null);
    }

    public static <TResult> Task<TResult> callInBackground(Callable<TResult> callable) {
        return call(callable, BACKGROUND_EXECUTOR, null);
    }

    public <TContinuationResult> Task<TContinuationResult> continueWith(Continuation<TResult, TContinuationResult> continuation) {
        return continueWith(continuation, IMMEDIATE_EXECUTOR, null);
    }

    public <TContinuationResult> Task<TContinuationResult> continueWithTask(Continuation<TResult, Task<TContinuationResult>> continuation) {
        return continueWithTask(continuation, IMMEDIATE_EXECUTOR, null);
    }

    public <TContinuationResult> Task<TContinuationResult> onSuccess(Continuation<TResult, TContinuationResult> continuation) {
        return onSuccess(continuation, IMMEDIATE_EXECUTOR, null);
    }

    public static <TResult> Task<TResult> forError(Exception exc) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        taskCompletionSource.LIZIZ(exc);
        return taskCompletionSource.getTask();
    }

    public static <TResult> Task<List<TResult>> whenAllResult(final Collection<? extends Task<TResult>> collection) {
        return (Task<List<TResult>>) whenAll(collection).onSuccess(new Continuation<Void, List<TResult>>() { // from class: X.02fn
            @Override // bolts.Continuation
            public final Object then(Task<Void> task) {
                if (collection.size() == 0) {
                    return Collections.emptyList();
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Task) it.next()).getResult());
                }
                return arrayList;
            }
        });
    }

    public static Task<Void> delay(long j) {
        C438660H1x c438660H1x = C438660H1x.LIZLLL;
        return delay(j, ThreadPoolHelper.getScheduledExecutor(), null);
    }

    public <TContinuationResult> Task<TContinuationResult> onSuccessTask(Continuation<TResult, Task<TContinuationResult>> continuation) {
        return onSuccessTask(continuation, IMMEDIATE_EXECUTOR);
    }

    public boolean trySetResult(TResult tresult) {
        synchronized (this.lock) {
            if (this.complete) {
                return false;
            }
            this.complete = true;
            this.result = tresult;
            this.lock.notifyAll();
            runContinuations();
            return true;
        }
    }

    public Task(boolean z) {
        if (z) {
            trySetCancelled();
        } else {
            trySetResult(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <TResult> Task<TResult> forResult(TResult tresult) {
        if (tresult == 0) {
            return (Task<TResult>) TASK_NULL;
        }
        if (tresult instanceof Boolean) {
            if (((Boolean) tresult).booleanValue()) {
                return (Task<TResult>) TASK_TRUE;
            }
            return (Task<TResult>) TASK_FALSE;
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        taskCompletionSource.LIZJ(tresult);
        return taskCompletionSource.getTask();
    }

    public static Task<Task<?>> whenAny(Collection<? extends Task<?>> collection) {
        if (collection.size() == 0) {
            return forResult(null);
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Iterator<? extends Task<?>> it = collection.iterator();
        while (it.hasNext()) {
            it.next().continueWith(new AContinuationS298S0200000_9(atomicBoolean, taskCompletionSource, 0));
        }
        return taskCompletionSource.getTask();
    }

    public static <TResult> Task<Task<TResult>> whenAnyResult(Collection<? extends Task<TResult>> collection) {
        if (collection.size() == 0) {
            return forResult(null);
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Iterator<? extends Task<TResult>> it = collection.iterator();
        while (it.hasNext()) {
            it.next().continueWith(new AContinuationS317S0200000_37(taskCompletionSource, atomicBoolean, 2));
        }
        return taskCompletionSource.getTask();
    }

    public boolean trySetError(Exception exc) {
        synchronized (this.lock) {
            if (this.complete) {
                return false;
            }
            this.complete = true;
            this.error = exc;
            this.errorHasBeenObserved = false;
            this.lock.notifyAll();
            runContinuations();
            if (!this.errorHasBeenObserved) {
                getUnobservedExceptionHandler();
            }
            return true;
        }
    }

    public Task(TResult tresult) {
        trySetResult(tresult);
    }

    public static Task<Void> whenAll(Collection<? extends Task<?>> collection) {
        if (collection.size() == 0) {
            return forResult(null);
        }
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        final ArrayList arrayList = new ArrayList();
        final Object obj = new Object();
        final AtomicInteger atomicInteger = new AtomicInteger(collection.size());
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Iterator<? extends Task<?>> it = collection.iterator();
        while (it.hasNext()) {
            it.next().continueWith(new Continuation<Object, Void>() { // from class: X.0TtZ
                @Override // bolts.Continuation
                public final Void then(Task<Object> task) {
                    if (task.isFaulted()) {
                        synchronized (obj) {
                            arrayList.add(task.getError());
                        }
                    }
                    if (task.isCancelled()) {
                        atomicBoolean.set(true);
                    }
                    if (atomicInteger.decrementAndGet() == 0) {
                        if (arrayList.size() != 0) {
                            if (arrayList.size() == 1) {
                                taskCompletionSource.LIZIZ((Exception) arrayList.get(0));
                            } else {
                                taskCompletionSource.LIZIZ(new AggregateException(String.format("There were %d exceptions.", Integer.valueOf(arrayList.size())), arrayList));
                                return null;
                            }
                        } else {
                            if (atomicBoolean.get()) {
                                taskCompletionSource.LIZ();
                                return null;
                            }
                            taskCompletionSource.LIZJ(null);
                            return null;
                        }
                    }
                    return null;
                }
            });
        }
        return taskCompletionSource.getTask();
    }

    public Task<Void> continueWhile(Callable<Boolean> callable, Continuation<Void, Task<Void>> continuation) {
        return continueWhile(callable, continuation, IMMEDIATE_EXECUTOR, null);
    }

    public <TContinuationResult> Task<TContinuationResult> onSuccessTask(Continuation<TResult, Task<TContinuationResult>> continuation, Executor executor) {
        return onSuccessTask(continuation, executor, null);
    }

    public static <TResult> Task<TResult> call(Callable<TResult> callable, C1894860zIf c1894860zIf) {
        return call(callable, IMMEDIATE_EXECUTOR, c1894860zIf);
    }

    public static <TResult> Task<TResult> callInBackground(Callable<TResult> callable, C1894860zIf c1894860zIf) {
        return call(callable, BACKGROUND_EXECUTOR, c1894860zIf);
    }

    public static Task<Void> delay(long j, C1894860zIf c1894860zIf) {
        C438660H1x c438660H1x = C438660H1x.LIZLLL;
        return delay(j, ThreadPoolHelper.getScheduledExecutor(), c1894860zIf);
    }

    public <TContinuationResult> Task<TContinuationResult> continueWith(Continuation<TResult, TContinuationResult> continuation, Executor executor) {
        return continueWith(continuation, executor, null);
    }

    public <TContinuationResult> Task<TContinuationResult> continueWithTask(Continuation<TResult, Task<TContinuationResult>> continuation, Executor executor) {
        return continueWithTask(continuation, executor, null);
    }

    public <TContinuationResult> Task<TContinuationResult> onSuccess(Continuation<TResult, TContinuationResult> continuation, Executor executor) {
        return onSuccess(continuation, executor, null);
    }

    public <TContinuationResult> Task<TContinuationResult> onSuccessTask(Continuation<TResult, Task<TContinuationResult>> continuation, C1894860zIf c1894860zIf) {
        return onSuccessTask(continuation, IMMEDIATE_EXECUTOR, c1894860zIf);
    }

    public static <TResult> Task<TResult> call(Callable<TResult> callable, Executor executor) {
        return call(callable, executor, null);
    }

    public <TContinuationResult> Task<TContinuationResult> continueWith(Continuation<TResult, TContinuationResult> continuation, C1894860zIf c1894860zIf) {
        return continueWith(continuation, IMMEDIATE_EXECUTOR, c1894860zIf);
    }

    public <TContinuationResult> Task<TContinuationResult> continueWithTask(Continuation<TResult, Task<TContinuationResult>> continuation, C1894860zIf c1894860zIf) {
        return continueWithTask(continuation, IMMEDIATE_EXECUTOR, c1894860zIf);
    }

    public <TContinuationResult> Task<TContinuationResult> onSuccess(Continuation<TResult, TContinuationResult> continuation, C1894860zIf c1894860zIf) {
        return onSuccess(continuation, IMMEDIATE_EXECUTOR, c1894860zIf);
    }

    public boolean waitForCompletion(long j, TimeUnit timeUnit) {
        boolean zIsCompleted;
        synchronized (this.lock) {
            if (!isCompleted()) {
                this.lock.wait(timeUnit.toMillis(j));
            }
            zIsCompleted = isCompleted();
        }
        return zIsCompleted;
    }

    public Task<Void> continueWhile(Callable<Boolean> callable, Continuation<Void, Task<Void>> continuation, C1894860zIf c1894860zIf) {
        return continueWhile(callable, continuation, IMMEDIATE_EXECUTOR, c1894860zIf);
    }

    public Task<Void> continueWhile(Callable<Boolean> callable, Continuation<Void, Task<Void>> continuation, Executor executor) {
        return continueWhile(callable, continuation, executor, null);
    }

    public static <TResult> Task<TResult> call(final Callable<TResult> callable, Executor executor, final C1894860zIf c1894860zIf) {
        Runnable runnableTrickTaskImpl;
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        try {
            if (callable instanceof RunnableTrick) {
                runnableTrickTaskImpl = new RunnableTrickTaskImpl(((RunnableTrick) callable)._$Trick$Key(), new Runnable() { // from class: X.0jic
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1894860zIf c1894860zIf2 = c1894860zIf;
                        if (c1894860zIf2 != null && c1894860zIf2.LIZ()) {
                            taskCompletionSource.LIZ();
                            return;
                        }
                        try {
                            taskCompletionSource.LIZJ(callable.call());
                        } catch (CancellationException unused) {
                            taskCompletionSource.LIZ();
                        } catch (Exception e) {
                            taskCompletionSource.LIZIZ(e);
                        }
                    }
                });
            } else {
                runnableTrickTaskImpl = new Runnable() { // from class: X.0jic
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1894860zIf c1894860zIf2 = c1894860zIf;
                        if (c1894860zIf2 != null && c1894860zIf2.LIZ()) {
                            taskCompletionSource.LIZ();
                            return;
                        }
                        try {
                            taskCompletionSource.LIZJ(callable.call());
                        } catch (CancellationException unused) {
                            taskCompletionSource.LIZ();
                        } catch (Exception e) {
                            taskCompletionSource.LIZIZ(e);
                        }
                    }
                };
            }
            executor.execute(runnableTrickTaskImpl);
        } catch (Exception e) {
            taskCompletionSource.LIZIZ(new ExecutorException(e));
        }
        return taskCompletionSource.getTask();
    }

    public static Task<Void> delay(long j, ScheduledExecutorService scheduledExecutorService, C1894860zIf c1894860zIf) {
        if (c1894860zIf != null && c1894860zIf.LIZ()) {
            return cancelled();
        }
        if (j <= 0) {
            return forResult(null);
        }
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable() { // from class: X.0zIc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                taskCompletionSource.trySetResult(null);
            }
        }, j, TimeUnit.MILLISECONDS);
        if (c1894860zIf != null) {
            c1894860zIf.LIZIZ(new Runnable() { // from class: X.0zIa
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    scheduledFutureSchedule.cancel(true);
                    taskCompletionSource.LIZ.trySetCancelled();
                }
            });
        }
        return taskCompletionSource.getTask();
    }

    public <TContinuationResult> Task<TContinuationResult> continueWith(Continuation<TResult, TContinuationResult> continuation, Executor executor, C1894860zIf c1894860zIf) {
        boolean zIsCompleted;
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        synchronized (this.lock) {
            zIsCompleted = isCompleted();
            if (!zIsCompleted) {
                this.continuations.add(new AContinuationS74S0400000_37(taskCompletionSource, continuation, executor, c1894860zIf, 0));
            }
        }
        if (zIsCompleted) {
            completeImmediately(taskCompletionSource, continuation, this, executor, c1894860zIf);
        }
        return taskCompletionSource.getTask();
    }

    public <TContinuationResult> Task<TContinuationResult> continueWithTask(Continuation<TResult, Task<TContinuationResult>> continuation, Executor executor, C1894860zIf c1894860zIf) {
        boolean zIsCompleted;
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        synchronized (this.lock) {
            zIsCompleted = isCompleted();
            if (!zIsCompleted) {
                this.continuations.add(new AContinuationS74S0400000_37(taskCompletionSource, continuation, executor, c1894860zIf, 1));
            }
        }
        if (zIsCompleted) {
            completeAfterTask(taskCompletionSource, continuation, this, executor, c1894860zIf);
        }
        return taskCompletionSource.getTask();
    }

    public <TContinuationResult> Task<TContinuationResult> onSuccess(Continuation<TResult, TContinuationResult> continuation, Executor executor, C1894860zIf c1894860zIf) {
        return continueWithTask(new AContinuationS317S0200000_37(continuation, c1894860zIf, 0), executor);
    }

    public <TContinuationResult> Task<TContinuationResult> onSuccessTask(Continuation<TResult, Task<TContinuationResult>> continuation, Executor executor, C1894860zIf c1894860zIf) {
        return continueWithTask(new AContinuationS317S0200000_37(continuation, c1894860zIf, 1), executor);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, X.0zIX] */
    public Task<Void> continueWhile(final Callable<Boolean> callable, final Continuation<Void, Task<Void>> continuation, final Executor executor, final C1894860zIf c1894860zIf) {
        final C1894820zIb c1894820zIb = new C1894820zIb();
        c1894820zIb.LIZ = new Continuation<Void, Task<Void>>() { // from class: X.0zIX
            @Override // bolts.Continuation
            public final Task<Void> then(Task<Void> task) {
                C1894860zIf c1894860zIf2 = c1894860zIf;
                if (c1894860zIf2 != null && c1894860zIf2.LIZ()) {
                    return Task.cancelled();
                }
                if (((Boolean) callable.call()).booleanValue()) {
                    return Task.forResult(null).onSuccessTask(continuation, executor).onSuccessTask((Continuation) c1894820zIb.LIZ, executor);
                }
                return Task.forResult(null);
            }
        };
        return makeVoid().continueWithTask((Continuation<Void, Task<TContinuationResult>>) c1894820zIb.LIZ, executor);
    }

    public static <TContinuationResult, TResult> void completeAfterTask(TaskCompletionSource<TContinuationResult> taskCompletionSource, Continuation<TResult, Task<TContinuationResult>> continuation, Task<TResult> task, Executor executor, C1894860zIf c1894860zIf) {
        try {
            executor.execute(new RunnableC1894790zIY(c1894860zIf, taskCompletionSource, continuation, task));
        } catch (Exception e) {
            taskCompletionSource.LIZIZ(new ExecutorException(e));
        }
    }

    public static <TContinuationResult, TResult> void completeImmediately(final TaskCompletionSource<TContinuationResult> taskCompletionSource, final Continuation<TResult, TContinuationResult> continuation, final Task<TResult> task, Executor executor, final C1894860zIf c1894860zIf) {
        try {
            executor.execute(new Runnable() { // from class: X.0jid
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1894860zIf c1894860zIf2 = c1894860zIf;
                    if (c1894860zIf2 != null && c1894860zIf2.LIZ()) {
                        taskCompletionSource.LIZ();
                        return;
                    }
                    try {
                        taskCompletionSource.LIZJ(continuation.then(task));
                    } catch (CancellationException unused) {
                        taskCompletionSource.LIZ();
                    } catch (Exception e) {
                        taskCompletionSource.LIZIZ(e);
                    }
                }
            });
        } catch (Exception e) {
            taskCompletionSource.LIZIZ(new ExecutorException(e));
        }
    }
}
