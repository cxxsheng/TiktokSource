package X;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subjects.UnicastSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.0sVE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1633570sVE<T, B, V> extends AbstractC1633650sVM<T, Object, Observable<T>> implements Disposable {
    public final ObservableSource<B> g;
    public final Function<? super B, ? extends ObservableSource<V>> h;
    public final int i;
    public final CompositeDisposable j;
    public Disposable k;
    public final AtomicReference<Disposable> l;

    /* renamed from: m, reason: collision with root package name */
    public final List<UnicastSubject<T>> f3516m;
    public final AtomicLong n;

    @Override // X.AbstractC1633650sVM, X.InterfaceC1633520sV9
    public final void LIZ(Observer<? super Observable<T>> observer, Object obj) {
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.d = true;
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.d;
    }

    @Override // io.reactivex.Observer
    public final void onComplete() throws Throwable {
        if (this.e) {
            return;
        }
        this.e = true;
        if (LIZIZ()) {
            LJI();
        }
        if (this.n.decrementAndGet() == 0) {
            this.j.dispose();
        }
        this.b.onComplete();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJI() throws Throwable {
        boolean z;
        MpscLinkedQueue mpscLinkedQueue = (MpscLinkedQueue) this.c;
        Observer<? super V> observer = this.b;
        List<UnicastSubject<T>> list = this.f3516m;
        int iLJFF = 1;
        while (true) {
            boolean z2 = this.e;
            Object objPoll = mpscLinkedQueue.poll();
            if (objPoll == null) {
                z = true;
            } else {
                z = false;
            }
            if (z2) {
                if (z) {
                    this.j.dispose();
                    DisposableHelper.dispose(this.l);
                    Throwable th = this.f;
                    if (th != null) {
                        Iterator it = ((ArrayList) list).iterator();
                        while (it.hasNext()) {
                            ((UnicastSubject) it.next()).onError(th);
                        }
                    } else {
                        Iterator it2 = ((ArrayList) list).iterator();
                        while (it2.hasNext()) {
                            ((UnicastSubject) it2.next()).onComplete();
                        }
                    }
                    ((ArrayList) list).clear();
                    return;
                }
            } else if (z) {
                iLJFF = LJFF(-iLJFF);
                if (iLJFF == 0) {
                    return;
                }
            }
            if (objPoll instanceof C1633760sVX) {
                C1633760sVX c1633760sVX = (C1633760sVX) objPoll;
                UnicastSubject<T> unicastSubject = c1633760sVX.LIZ;
                if (unicastSubject != null) {
                    if (((ArrayList) list).remove(unicastSubject)) {
                        c1633760sVX.LIZ.onComplete();
                        if (this.n.decrementAndGet() == 0) {
                            this.j.dispose();
                            DisposableHelper.dispose(this.l);
                            return;
                        }
                    } else {
                        continue;
                    }
                } else if (!this.d) {
                    final UnicastSubject unicastSubject2 = new UnicastSubject(this.i);
                    ((ArrayList) list).add(unicastSubject2);
                    observer.onNext(unicastSubject2);
                    try {
                        ObservableSource<V> observableSourceApply = this.h.apply(c1633760sVX.LIZIZ);
                        ObjectHelper.requireNonNull(observableSourceApply, "The ObservableSource supplied is null");
                        ObservableSource<V> observableSource = observableSourceApply;
                        AbstractC1630430sQA<V> abstractC1630430sQA = new AbstractC1630430sQA<V>(this, unicastSubject2) { // from class: X.0sVN
                            public final C1633570sVE<T, ?, V> b;
                            public final UnicastSubject<T> c;
                            public boolean d;

                            @Override // io.reactivex.Observer
                            public final void onComplete() throws Throwable {
                                if (this.d) {
                                    return;
                                }
                                this.d = true;
                                C1633570sVE<T, ?, V> c1633570sVE = this.b;
                                c1633570sVE.j.delete(this);
                                c1633570sVE.c.offer(new C1633760sVX(this.c, null));
                                if (c1633570sVE.LIZIZ()) {
                                    c1633570sVE.LJI();
                                }
                            }

                            @Override // io.reactivex.Observer
                            public final void onNext(V v) throws Throwable {
                                dispose();
                                onComplete();
                            }

                            @Override // io.reactivex.Observer
                            public final void onError(Throwable th2) throws Throwable {
                                if (this.d) {
                                    RxJavaPlugins.LIZJ(th2);
                                    return;
                                }
                                this.d = true;
                                C1633570sVE<T, ?, V> c1633570sVE = this.b;
                                c1633570sVE.k.dispose();
                                c1633570sVE.j.dispose();
                                c1633570sVE.onError(th2);
                            }

                            {
                                this.b = this;
                                this.c = unicastSubject2;
                            }
                        };
                        if (this.j.add(abstractC1630430sQA)) {
                            this.n.getAndIncrement();
                            observableSource.subscribe(abstractC1630430sQA);
                        }
                    } catch (Throwable th2) {
                        C19882812k3.LIZ(th2);
                        this.d = true;
                        observer.onError(th2);
                    }
                }
            } else {
                Iterator it3 = ((ArrayList) list).iterator();
                while (it3.hasNext()) {
                    UnicastSubject unicastSubject3 = (UnicastSubject) it3.next();
                    NotificationLite.getValue(objPoll);
                    unicastSubject3.onNext(objPoll);
                }
            }
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) throws Throwable {
        if (this.e) {
            RxJavaPlugins.LIZJ(th);
            return;
        }
        this.f = th;
        this.e = true;
        if (LIZIZ()) {
            LJI();
        }
        if (this.n.decrementAndGet() == 0) {
            this.j.dispose();
        }
        this.b.onError(th);
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) throws Throwable {
        if (LIZJ()) {
            Iterator it = ((ArrayList) this.f3516m).iterator();
            while (it.hasNext()) {
                ((UnicastSubject) it.next()).onNext(t2);
            }
            if (LJFF(-1) == 0) {
                return;
            }
        } else {
            InterfaceC1630070sPa interfaceC1630070sPa = this.c;
            NotificationLite.next(t2);
            interfaceC1630070sPa.offer(t2);
            if (!LIZIZ()) {
                return;
            }
        }
        LJI();
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.k, disposable)) {
            this.k = disposable;
            this.b.onSubscribe(this);
            if (this.d) {
                return;
            }
            AbstractC1630430sQA<B> abstractC1630430sQA = new AbstractC1630430sQA<B>(this) { // from class: X.0sVP
                public final C1633570sVE<T, B, ?> b;

                @Override // io.reactivex.Observer
                public final void onComplete() throws Throwable {
                    this.b.onComplete();
                }

                {
                    this.b = this;
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable th) throws Throwable {
                    C1633570sVE<T, B, ?> c1633570sVE = this.b;
                    c1633570sVE.k.dispose();
                    c1633570sVE.j.dispose();
                    c1633570sVE.onError(th);
                }

                @Override // io.reactivex.Observer
                public final void onNext(B b) throws Throwable {
                    C1633570sVE<T, B, ?> c1633570sVE = this.b;
                    c1633570sVE.c.offer(new C1633760sVX(null, b));
                    if (c1633570sVE.LIZIZ()) {
                        c1633570sVE.LJI();
                    }
                }
            };
            AtomicReference<Disposable> atomicReference = this.l;
            while (!atomicReference.compareAndSet(null, abstractC1630430sQA)) {
                if (atomicReference.get() != null) {
                    return;
                }
            }
            this.n.getAndIncrement();
            this.g.subscribe(abstractC1630430sQA);
        }
    }

    public C1633570sVE(C1633020sUL c1633020sUL, ObservableSource observableSource, Function function, int i) {
        super(c1633020sUL, new MpscLinkedQueue());
        this.l = new AtomicReference<>();
        AtomicLong atomicLong = new AtomicLong();
        this.n = atomicLong;
        this.g = observableSource;
        this.h = function;
        this.i = i;
        this.j = new CompositeDisposable();
        this.f3516m = new ArrayList();
        atomicLong.lazySet(1L);
    }
}
