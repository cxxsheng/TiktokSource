package X;

import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import rx.Subscriber;

/* renamed from: X.1H2t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2355601H2t<T> extends Subscriber<T> {
    public static final C2355611H2u f = new InterfaceC2355561H2p<Object>() { // from class: X.1H2u
        @Override // X.InterfaceC2355561H2p
        public final void onCompleted() {
        }

        @Override // X.InterfaceC2355561H2p
        public final void onError(Throwable th) {
        }

        @Override // X.InterfaceC2355561H2p
        public final void onNext(Object obj) {
        }
    };
    public final InterfaceC2355561H2p<T> a;
    public final List<T> b;
    public final List<Throwable> c;
    public final CountDownLatch d;
    public volatile Thread e;

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        try {
            this.e = ThreadMethodProxy.currentThread();
            this.a.onCompleted();
        } finally {
            this.d.countDown();
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        try {
            this.e = ThreadMethodProxy.currentThread();
            ((ArrayList) this.c).add(th);
            this.a.onError(th);
        } finally {
            this.d.countDown();
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) {
        this.e = ThreadMethodProxy.currentThread();
        ((ArrayList) this.b).add(t2);
        ((ArrayList) this.b).size();
        this.a.onNext(t2);
    }

    public C2355601H2t(long j) {
        C2355611H2u c2355611H2u = f;
        this.d = new CountDownLatch(1);
        this.a = c2355611H2u;
        if (j >= 0) {
            request(j);
        }
        this.b = new ArrayList();
        this.c = new ArrayList();
    }
}
