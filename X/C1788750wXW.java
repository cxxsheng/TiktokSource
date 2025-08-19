package X;

import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.lifecycle.LiveData;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0wXW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1788750wXW<T> extends LiveData<T> {
    public final RoomDatabase a;
    public final boolean b;
    public final Callable<T> c;
    public final C1788780wXZ d;
    public final C1788770wXY e;
    public final AtomicBoolean f = new AtomicBoolean(true);
    public final AtomicBoolean g = new AtomicBoolean(false);
    public final AtomicBoolean h = new AtomicBoolean(false);
    public final RunnableC1788740wXV i = new Runnable() { // from class: X.0wXV
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.h.compareAndSet(false, true)) {
                this.a.a.getInvalidationTracker().addWeakObserver(this.a.e);
            }
            while (this.a.g.compareAndSet(false, true)) {
                Object objCall = null;
                boolean z = false;
                while (this.a.f.compareAndSet(true, false)) {
                    try {
                        try {
                            objCall = this.a.c.call();
                            z = true;
                        } catch (Exception e) {
                            throw new RuntimeException("Exception while computing database live data.", e);
                        }
                    } finally {
                        this.a.g.set(false);
                    }
                }
                if (z) {
                    this.a.postValue(objCall);
                }
                if (!z || !this.a.f.get()) {
                    return;
                }
            }
        }
    };
    public final RunnableC1788760wXX j = new Runnable() { // from class: X.0wXX
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            Executor queryExecutor;
            boolean zHasActiveObservers = this.a.hasActiveObservers();
            if (this.a.f.compareAndSet(false, true) && zHasActiveObservers) {
                C1788750wXW c1788750wXW = this.a;
                if (c1788750wXW.b) {
                    queryExecutor = c1788750wXW.a.getTransactionExecutor();
                } else {
                    queryExecutor = c1788750wXW.a.getQueryExecutor();
                }
                queryExecutor.execute(this.a.i);
            }
        }
    };

    @Override // androidx.lifecycle.LiveData
    public final void onInactive() {
        super.onInactive();
        this.d.LIZ.remove(this);
    }

    @Override // androidx.lifecycle.LiveData
    public final void onActive() {
        Executor queryExecutor;
        super.onActive();
        this.d.LIZ.add(this);
        if (this.b) {
            queryExecutor = this.a.getTransactionExecutor();
        } else {
            queryExecutor = this.a.getQueryExecutor();
        }
        queryExecutor.execute(this.i);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0wXV] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wXX] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0wXY] */
    public C1788750wXW(RoomDatabase roomDatabase, C1788780wXZ c1788780wXZ, boolean z, Callable<T> callable, final String[] strArr) {
        this.a = roomDatabase;
        this.b = z;
        this.c = callable;
        this.d = c1788780wXZ;
        this.e = new InvalidationTracker.Observer(strArr) { // from class: X.0wXY
            @Override // androidx.room.InvalidationTracker.Observer
            public final void onInvalidated(Set<String> set) {
                ArchTaskExecutor.getInstance().executeOnMainThread(this.LIZ.j);
            }
        };
    }
}
