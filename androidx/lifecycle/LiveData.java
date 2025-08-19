package androidx.lifecycle;

import X.C1899780zQb;
import X.C2181711AJy;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes42.dex */
public abstract class LiveData<T> {
    public static final Object NOT_SET = new Object();
    public int mActiveCount;
    public boolean mChangingActiveState;
    public volatile Object mData;
    public final Object mDataLock;
    public boolean mDispatchInvalidated;
    public boolean mDispatchingValue;
    public C1899780zQb<Observer<? super T>, LiveData<T>.d> mObservers;
    public volatile Object mPendingData;
    public final Runnable mPostValueRunnable;
    public int mVersion;

    public void onActive() {
    }

    public void onInactive() {
    }

    public int getVersion() {
        return this.mVersion;
    }

    public boolean hasActiveObservers() {
        if (this.mActiveCount > 0) {
            return true;
        }
        return false;
    }

    public T getValue() {
        T t2 = (T) this.mData;
        if (t2 != NOT_SET) {
            return t2;
        }
        return null;
    }

    public boolean hasObservers() {
        if (this.mObservers.size() > 0) {
            return true;
        }
        return false;
    }

    public boolean isInitialized() {
        if (this.mData != NOT_SET) {
            return true;
        }
        return false;
    }

    public LiveData() {
        this.mDataLock = new Object();
        this.mObservers = new C1899780zQb<>();
        this.mActiveCount = 0;
        Object obj = NOT_SET;
        this.mPendingData = obj;
        this.mPostValueRunnable = new Runnable() { // from class: X.1AK0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object obj2;
                synchronized (this.a.mDataLock) {
                    obj2 = this.a.mPendingData;
                    this.a.mPendingData = LiveData.NOT_SET;
                }
                this.a.setValue(obj2);
            }
        };
        this.mData = obj;
        this.mVersion = -1;
    }

    public abstract class d {
        public final Observer<? super T> a;
        public boolean b;
        public int mLastVersion = -1;

        public void LIZIZ() {
        }

        public boolean LIZJ(LifecycleOwner lifecycleOwner) {
            return false;
        }

        public abstract boolean LIZLLL();

        public final void LIZ(boolean z) {
            int i;
            if (z == this.b) {
                return;
            }
            this.b = z;
            LiveData liveData = LiveData.this;
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            liveData.changeActiveCounter(i);
            if (this.b) {
                LiveData.this.dispatchingValue(this);
            }
        }

        public d(Observer<? super T> observer) {
            this.a = observer;
        }
    }

    public void postValue(T t2) {
        boolean z;
        synchronized (this.mDataLock) {
            if (this.mPendingData == NOT_SET) {
                z = true;
            } else {
                z = false;
            }
            this.mPendingData = t2;
        }
        if (!z) {
            return;
        }
        ArchTaskExecutor.getInstance().postToMainThread(this.mPostValueRunnable);
    }

    public void removeObserver(Observer<? super T> observer) {
        assertMainThread("removeObserver");
        LiveData<T>.d dVarLIZLLL = this.mObservers.LIZLLL(observer);
        if (dVarLIZLLL == null) {
            return;
        }
        dVarLIZLLL.LIZIZ();
        dVarLIZLLL.LIZ(false);
    }

    public void setValue(T t2) {
        assertMainThread("setValue");
        this.mVersion++;
        this.mData = t2;
        dispatchingValue(null);
    }

    public static void assertMainThread(String str) {
        if (ArchTaskExecutor.getInstance().LIZIZ()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cannot invoke ");
        sb.append(str);
        sb.append(" on a background thread");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    private void considerNotify(LiveData<T>.d dVar) {
        if (!dVar.b) {
            return;
        }
        if (!dVar.LIZLLL()) {
            dVar.LIZ(false);
            return;
        }
        int i = dVar.mLastVersion;
        int i2 = this.mVersion;
        if (i >= i2) {
            return;
        }
        dVar.mLastVersion = i2;
        dVar.a.onChanged((Object) this.mData);
    }

    public void changeActiveCounter(int i) {
        boolean z;
        int i2 = this.mActiveCount;
        this.mActiveCount = i + i2;
        if (this.mChangingActiveState) {
            return;
        }
        this.mChangingActiveState = true;
        while (true) {
            try {
                int i3 = this.mActiveCount;
                if (i2 != i3) {
                    if (i2 == 0) {
                        if (i3 > 0) {
                            onActive();
                        }
                    } else {
                        if (i2 > 0 && i3 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (0 == 0) {
                            if (z) {
                                onInactive();
                            }
                        } else {
                            onActive();
                        }
                    }
                    i2 = i3;
                } else {
                    return;
                }
            } finally {
                this.mChangingActiveState = false;
            }
        }
    }

    public void dispatchingValue(LiveData<T>.d dVar) {
        if (this.mDispatchingValue) {
            this.mDispatchInvalidated = true;
            return;
        }
        this.mDispatchingValue = true;
        do {
            this.mDispatchInvalidated = false;
            if (dVar != null) {
                considerNotify(dVar);
                dVar = null;
            } else {
                C1899780zQb<Observer<? super T>, LiveData<T>.d>.d dVarIteratorWithAdditions = this.mObservers.iteratorWithAdditions();
                while (dVarIteratorWithAdditions.hasNext()) {
                    considerNotify((d) ((Map.Entry) dVarIteratorWithAdditions.next()).getValue());
                    if (this.mDispatchInvalidated) {
                        break;
                    }
                }
            }
        } while (this.mDispatchInvalidated);
        this.mDispatchingValue = false;
    }

    public void observeForever(final Observer<? super T> observer) {
        assertMainThread("observeForever");
        LiveData<T>.d dVar = new LiveData<T>.d(this, observer) { // from class: X.1AJz
            @Override // androidx.lifecycle.LiveData.d
            public final boolean LIZLLL() {
                return true;
            }
        };
        LiveData<T>.d dVarLIZ = this.mObservers.LIZ(observer, dVar);
        if (!(dVarLIZ instanceof C2181711AJy)) {
            if (dVarLIZ != null) {
                return;
            }
            dVar.LIZ(true);
            return;
        }
        throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
    }

    public void removeObservers(LifecycleOwner lifecycleOwner) {
        assertMainThread("removeObservers");
        Iterator<Map.Entry<Observer<? super T>, LiveData<T>.d>> it = this.mObservers.iterator();
        while (it.hasNext()) {
            Map.Entry<Observer<? super T>, LiveData<T>.d> next = it.next();
            if (next.getValue().LIZJ(lifecycleOwner)) {
                removeObserver(next.getKey());
            }
        }
    }

    public LiveData(T t2) {
        this.mDataLock = new Object();
        this.mObservers = new C1899780zQb<>();
        this.mActiveCount = 0;
        this.mPendingData = NOT_SET;
        this.mPostValueRunnable = new Runnable() { // from class: X.1AK0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object obj2;
                synchronized (this.a.mDataLock) {
                    obj2 = this.a.mPendingData;
                    this.a.mPendingData = LiveData.NOT_SET;
                }
                this.a.setValue(obj2);
            }
        };
        this.mData = t2;
        this.mVersion = 0;
    }

    public void observe(LifecycleOwner lifecycleOwner, Observer<? super T> observer) {
        assertMainThread("observe");
        if (lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        C2181711AJy c2181711AJy = new C2181711AJy(this, lifecycleOwner, observer);
        LiveData<T>.d dVarLIZ = this.mObservers.LIZ(observer, c2181711AJy);
        if (dVarLIZ != null) {
            if (dVarLIZ.LIZJ(lifecycleOwner)) {
            } else {
                throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
            }
        } else {
            lifecycleOwner.getLifecycle().addObserver(c2181711AJy);
        }
    }
}
