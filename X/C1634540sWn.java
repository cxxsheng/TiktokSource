package X;

import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.reactivestreams.Subscription;

/* renamed from: X.0sWn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1634540sWn<T> implements Subscription, Observer<T> {
    public final InterfaceC1631510sRu<? super T> a;
    public final LifecycleOwner b;
    public final LiveData<T> c;
    public volatile boolean d;
    public boolean e;
    public long f;
    public T g;

    @Override // org.reactivestreams.Subscription
    public final void cancel() {
        if (this.d) {
            return;
        }
        this.d = true;
        ArchTaskExecutor.getInstance().executeOnMainThread(new Runnable() { // from class: X.0sWp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1634540sWn c1634540sWn = this.a;
                if (c1634540sWn.e) {
                    c1634540sWn.c.removeObserver(c1634540sWn);
                    this.a.e = false;
                }
                this.a.g = null;
            }
        });
    }

    @Override // org.reactivestreams.Subscription
    public final void request(final long j) {
        if (this.d) {
            return;
        }
        ArchTaskExecutor.getInstance().executeOnMainThread(new Runnable() { // from class: X.0sWo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long j2;
                if (this.b.d) {
                    return;
                }
                long j3 = j;
                if (j3 <= 0) {
                    this.b.d = true;
                    C1634540sWn c1634540sWn = this.b;
                    if (c1634540sWn.e) {
                        c1634540sWn.c.removeObserver(c1634540sWn);
                        this.b.e = false;
                    }
                    C1634540sWn c1634540sWn2 = this.b;
                    c1634540sWn2.g = null;
                    c1634540sWn2.a.onError(new IllegalArgumentException("Non-positive request"));
                    return;
                }
                C1634540sWn c1634540sWn3 = this.b;
                long j4 = c1634540sWn3.f;
                if (j4 + j3 >= j4) {
                    j2 = j4 + j3;
                } else {
                    j2 = Long.MAX_VALUE;
                }
                c1634540sWn3.f = j2;
                if (!c1634540sWn3.e) {
                    c1634540sWn3.e = true;
                    c1634540sWn3.c.observe(c1634540sWn3.b, c1634540sWn3);
                    return;
                }
                T t2 = c1634540sWn3.g;
                if (t2 == 0) {
                    return;
                }
                c1634540sWn3.onChanged(t2);
                this.b.g = null;
            }
        });
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(T t2) {
        if (this.d) {
            return;
        }
        if (this.f > 0) {
            this.g = null;
            this.a.onNext(t2);
            long j = this.f;
            if (j != Long.MAX_VALUE) {
                this.f = j - 1;
                return;
            }
            return;
        }
        this.g = t2;
    }

    public C1634540sWn(InterfaceC1631510sRu<? super T> interfaceC1631510sRu, LifecycleOwner lifecycleOwner, LiveData<T> liveData) {
        this.a = interfaceC1631510sRu;
        this.b = lifecycleOwner;
        this.c = liveData;
    }
}
