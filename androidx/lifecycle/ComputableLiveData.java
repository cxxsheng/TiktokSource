package androidx.lifecycle;

import Y.ARunnableS382S0100000_46;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.lifecycle.ComputableLiveData;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public abstract class ComputableLiveData<T> {
    public final LiveData<T> _liveData;
    public final AtomicBoolean computing;
    public final Executor executor;
    public final AtomicBoolean invalid;
    public final Runnable invalidationRunnable;
    public final LiveData<T> liveData;
    public final Runnable refreshRunnable;

    public static /* synthetic */ void getInvalidationRunnable$lifecycle_livedata_release$annotations() {
    }

    public static /* synthetic */ void getRefreshRunnable$lifecycle_livedata_release$annotations() {
    }

    public abstract T compute();

    public final AtomicBoolean getComputing$lifecycle_livedata_release() {
        return this.computing;
    }

    public final Executor getExecutor$lifecycle_livedata_release() {
        return this.executor;
    }

    public final AtomicBoolean getInvalid$lifecycle_livedata_release() {
        return this.invalid;
    }

    public LiveData<T> getLiveData() {
        return this.liveData;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ComputableLiveData() {
        Executor iOThreadExecutor = ArchTaskExecutor.getIOThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(iOThreadExecutor, "getIOThreadExecutor()");
        this(iOThreadExecutor);
    }

    public void invalidate() {
        ArchTaskExecutor.getInstance().executeOnMainThread(this.invalidationRunnable);
    }

    public ComputableLiveData(Executor executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.executor = executor;
        LiveData<T> liveData = new LiveData<T>(this) { // from class: X.1AJY
            public final /* synthetic */ ComputableLiveData<T> a;

            @Override // androidx.lifecycle.LiveData
            public final void onActive() {
                this.a.getExecutor$lifecycle_livedata_release().execute(this.a.refreshRunnable);
            }

            {
                this.a = this;
            }
        };
        this._liveData = liveData;
        this.liveData = liveData;
        this.invalid = new AtomicBoolean(true);
        this.computing = new AtomicBoolean(false);
        this.refreshRunnable = new ARunnableS382S0100000_46(this, 0);
        this.invalidationRunnable = new ARunnableS382S0100000_46(this, 1);
    }

    public static final void invalidationRunnable$lambda$1(ComputableLiveData this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        boolean zHasActiveObservers = this$0.getLiveData().hasActiveObservers();
        if (this$0.invalid.compareAndSet(false, true) && zHasActiveObservers) {
            this$0.executor.execute(this$0.refreshRunnable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void refreshRunnable$lambda$0(ComputableLiveData this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        do {
            if (this$0.computing.compareAndSet(false, true)) {
                Object objCompute = null;
                boolean z = false;
                while (this$0.invalid.compareAndSet(true, false)) {
                    try {
                        objCompute = this$0.compute();
                        z = true;
                    } finally {
                        this$0.computing.set(false);
                    }
                }
                if (z) {
                    this$0.getLiveData().postValue(objCompute);
                }
                if (!z) {
                    return;
                }
            } else {
                return;
            }
        } while (this$0.invalid.get());
    }
}
