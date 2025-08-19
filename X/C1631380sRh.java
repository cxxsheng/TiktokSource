package X;

import com.bytedance.android.live.core.utils.rxutils.autodispose.AutoDisposingSubscriberImpl;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import org.reactivestreams.Publisher;

/* renamed from: X.0sRh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631380sRh implements InterfaceC1631180sRN<Object> {
    public final /* synthetic */ CompletableSource LIZ;
    public final /* synthetic */ InterfaceC1631540sRx LIZIZ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0sRm] */
    @Override // X.InterfaceC1631280sRX
    public final C1631430sRm LIZ(final Completable completable) {
        InterfaceC1631540sRx interfaceC1631540sRx = this.LIZIZ;
        if (interfaceC1631540sRx != null) {
            completable = completable.compose(interfaceC1631540sRx);
        }
        return new InterfaceC1709206fv() { // from class: X.0sRm
            @Override // X.InterfaceC1709206fv
            public final Disposable LIZ(Action action) {
                final Completable completable2 = completable;
                final CompletableSource completableSource = this.LIZIZ.LIZ;
                return new Completable(completable2, completableSource) { // from class: X.0sRn
                    public final Completable a;
                    public final CompletableSource b;

                    @Override // io.reactivex.Completable
                    public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) throws Throwable {
                        this.a.subscribe(new C1631450sRo(interfaceC1629260sOH, this.b));
                    }

                    {
                        this.a = completable2;
                        this.b = completableSource;
                    }
                }.subscribe(action);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0sRk] */
    @Override // X.InterfaceC1631470sRq
    public final C1631410sRk LIZIZ(final Flowable flowable) {
        InterfaceC1631540sRx interfaceC1631540sRx = this.LIZIZ;
        if (interfaceC1631540sRx != null) {
            flowable = flowable.LIZLLL(interfaceC1631540sRx);
        }
        return new InterfaceC1647906Qo<Object>() { // from class: X.0sRk
            @Override // X.InterfaceC1647906Qo
            public final LambdaSubscriber LIZ(Consumer consumer) {
                final Flowable flowable2 = flowable;
                final CompletableSource completableSource = this.LIZIZ.LIZ;
                return (LambdaSubscriber) new Flowable<T>(completableSource, flowable2) { // from class: X.0sRl
                    public final Publisher<T> b;
                    public final CompletableSource c;

                    @Override // io.reactivex.Flowable
                    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
                        this.b.subscribe(new AutoDisposingSubscriberImpl(this.c, interfaceC1631510sRu));
                    }

                    {
                        this.b = flowable2;
                        this.c = completableSource;
                    }
                }.LJJIJ(consumer);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0sPu] */
    @Override // X.InterfaceC1630910sQw
    public final C1630270sPu LIZJ(final Maybe maybe) {
        InterfaceC1631540sRx interfaceC1631540sRx = this.LIZIZ;
        if (interfaceC1631540sRx != null) {
            maybe = maybe.LJI(interfaceC1631540sRx);
        }
        return new InterfaceC1419000mv9<Object>() { // from class: X.0sPu
            @Override // X.InterfaceC1419000mv9
            public final Disposable LIZ(Consumer<? super Object> consumer) {
                return new C1630250sPs(maybe, this.LIZIZ.LIZ).subscribe(consumer);
            }

            @Override // X.InterfaceC1419000mv9
            public final Disposable LIZJ(Consumer<? super Object> consumer, Consumer<? super Throwable> consumer2) {
                return new C1630250sPs(maybe, this.LIZIZ.LIZ).subscribe(consumer, consumer2);
            }
        };
    }

    @Override // X.InterfaceC293430BVi
    public final Object apply(final Single single) {
        InterfaceC1631540sRx interfaceC1631540sRx = this.LIZIZ;
        if (interfaceC1631540sRx != null) {
            single = single.compose(interfaceC1631540sRx);
        }
        return new InterfaceC1419010mvA<Object>() { // from class: X.0sPy
            @Override // X.InterfaceC1419010mvA
            public final Disposable LIZ(Consumer<? super Object> consumer) {
                return new C1630290sPw(single, this.LIZIZ.LIZ).subscribe(consumer);
            }

            @Override // X.InterfaceC1419010mvA
            public final Disposable LIZIZ(C1423940n37 c1423940n37) {
                return new C1630290sPw(single, this.LIZIZ.LIZ).subscribe(c1423940n37);
            }

            @Override // X.InterfaceC1419010mvA
            public final Disposable LIZJ(Consumer<? super Object> consumer, Consumer<? super Throwable> consumer2) {
                return new C1630290sPw(single, this.LIZIZ.LIZ).subscribe(consumer, consumer2);
            }
        };
    }

    @Override // X.InterfaceC289510BGg
    public final Object apply(final Observable observable) {
        InterfaceC1631540sRx interfaceC1631540sRx = this.LIZIZ;
        if (interfaceC1631540sRx != null) {
            observable = observable.compose(interfaceC1631540sRx);
        }
        return new InterfaceC918970Zue<Object>() { // from class: X.0sRi
            @Override // X.InterfaceC918970Zue
            public final Disposable LIZIZ() {
                return new C1631400sRj(this.LIZIZ.LIZ, observable).subscribe();
            }

            @Override // X.InterfaceC918970Zue
            public final Disposable LIZ(Consumer<? super Object> consumer) {
                return new C1631400sRj(this.LIZIZ.LIZ, observable).subscribe(consumer);
            }

            @Override // X.InterfaceC918970Zue
            public final void subscribe(Observer<? super Object> observer) {
                new C1631400sRj(this.LIZIZ.LIZ, observable).subscribe(observer);
            }

            @Override // X.InterfaceC918970Zue
            public final Disposable LIZJ(Consumer<? super Object> consumer, Consumer<? super Throwable> consumer2) {
                return new C1631400sRj(this.LIZIZ.LIZ, observable).subscribe(consumer, consumer2);
            }

            @Override // X.InterfaceC918970Zue
            public final Disposable LIZLLL(Consumer<? super Object> consumer, Consumer<? super Throwable> consumer2, Action action) {
                return new C1631400sRj(this.LIZIZ.LIZ, observable).subscribe(consumer, consumer2, action);
            }
        };
    }

    public C1631380sRh(Completable completable, C945080aal c945080aal) {
        this.LIZ = completable;
        this.LIZIZ = c945080aal;
    }
}
