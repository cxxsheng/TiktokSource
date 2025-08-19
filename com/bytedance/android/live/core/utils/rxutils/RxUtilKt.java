package com.bytedance.android.live.core.utils.rxutils;

import X.AbstractC1597450rYy;
import X.C1630320sPz;
import X.InterfaceC1630620sQT;
import Y.AConsumerS119S0100000_32;
import Y.AOSubscribeS70S0110000_32;
import Y.AObjectS64S0200000_2;
import android.animation.Animator;
import android.os.CountDownTimer;
import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import io.reactivex.Completable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.functions.Action;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS419S0000000_6;
import kotlin.jvm.internal.ALambdaS53S1000000_2;
import kotlin.jvm.internal.ALambdaS6S0410000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes27.dex */
public final class RxUtilKt {
    public static final <T> Observable<Pair<T, T>> LIZLLL(final Observable<T> observable) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Observable<Pair<T, T>> observableDefer = Observable.defer(new Callable() { // from class: X.02Kf
            @Override // java.util.concurrent.Callable
            public final Object call() {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                return observable.map(new C612302Kg(new Function1<Object, Pair<Object, Object>>() { // from class: com.bytedance.android.live.core.utils.rxutils.RxUtilKt$diff$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Pair<Object, Object> invoke(Object it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        Pair<Object, Object> pair = TuplesKt.to(objectRef.element, it);
                        objectRef.element = it;
                        return pair;
                    }
                }));
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableDefer, "defer(...)");
        return observableDefer;
    }

    public static final <T> Observable<T> LJ(Observable<T> observable) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Observable<T> observableObserveOn = observable.observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    public static final <T> Single<T> LJFF(Single<T> single) {
        Intrinsics.checkNotNullParameter(single, "<this>");
        Single<T> singleObserveOn = single.observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(singleObserveOn, "observeOn(...)");
        return singleObserveOn;
    }

    public static final Completable observeOnUi(Completable completable) {
        Intrinsics.checkNotNullParameter(completable, "<this>");
        Completable completableObserveOn = completable.observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(completableObserveOn, "observeOn(...)");
        return completableObserveOn;
    }

    public static final void LIZIZ(Disposable disposable, CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        if (compositeDisposable != null) {
            compositeDisposable.add(disposable);
        }
    }

    public static final Observable<Long> LIZJ(final long j, final long j2) {
        Observable<Long> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0s4C
            /* JADX WARN: Type inference failed for: r1v0, types: [X.075g, android.os.CountDownTimer, java.lang.Object] */
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<Long> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                final ?? r1 = new CountDownTimer(j, j2) { // from class: X.075g
                    public AsyncContext _async_context;

                    @Override // android.os.CountDownTimer
                    public final void onFinish() {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            emitter.onNext(0L);
                            emitter.onComplete();
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    @Override // android.os.CountDownTimer
                    public final void onTick(long j3) {
                        emitter.onNext(Long.valueOf(j3));
                    }
                };
                emitter.setCancellable(new InterfaceC1630620sQT() { // from class: X.0s4D
                    @Override // X.InterfaceC1630620sQT
                    public final void cancel() {
                        cancel();
                    }
                });
                CallbackContextCarrier.captureAndSet(r1);
                r1.start();
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public static final <T extends Animator> Disposable LIZ(final T t2, final boolean z) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        Disposable disposableLIZ = Disposables.LIZ(new Action() { // from class: X.0lQL
            @Override // io.reactivex.functions.Action
            public final void run() {
                if (z) {
                    t2.cancel();
                } else {
                    t2.end();
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(...)");
        return disposableLIZ;
    }

    public static final void LJI(SingleEmitter singleEmitter, AbstractC1597450rYy t2) {
        Intrinsics.checkNotNullParameter(singleEmitter, "<this>");
        Intrinsics.checkNotNullParameter(t2, "t");
        if (!singleEmitter.isDisposed()) {
            singleEmitter.onSuccess(t2);
        }
    }

    public static final Observable<Unit> getOnGlobalLayoutObservable(final View view, final boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Observable<Unit> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.live.core.utils.rxutils.RxUtilKt.getOnGlobalLayoutObservable.1
            /* JADX WARN: Type inference failed for: r6v0, types: [X.0ZO1, android.view.ViewTreeObserver$OnGlobalLayoutListener] */
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<Unit> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                final ?? r6 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0ZO1
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        emitter.onNext(Unit.INSTANCE);
                    }
                };
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                View view2 = view;
                Intrinsics.checkNotNullParameter(view2, "<this>");
                Observable observableCreate2 = Observable.create(new AOSubscribeS70S0110000_32(view2, 1));
                Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
                final Disposable disposableSubscribe = observableCreate2.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS6S0410000_7(objectRef, (Ref.ObjectRef<ViewTreeObserver>) view, (View) r6, (ViewTreeObserver.OnGlobalLayoutListener) z, (boolean) emitter, (ObservableEmitter<Unit>) 0), 12));
                emitter.setCancellable(new InterfaceC1630620sQT() { // from class: X.0r2j
                    @Override // X.InterfaceC1630620sQT
                    public final void cancel() {
                        disposableSubscribe.dispose();
                        ViewTreeObserver viewTreeObserver = objectRef.element;
                        if (viewTreeObserver != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, r6);
                        }
                    }
                });
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public static final <T> Observable<T> takeUntil(Observable<T> observable, Completable completable) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Intrinsics.checkNotNullParameter(completable, "completable");
        Observable<T> observableTakeUntil = observable.takeUntil(completable.toObservable());
        Intrinsics.checkNotNullExpressionValue(observableTakeUntil, "takeUntil(...)");
        return observableTakeUntil;
    }

    public static final <T> Disposable LJII(Observable<T> observable, Function1<? super T, Unit> onNext) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Intrinsics.checkNotNullParameter(onNext, "onNext");
        return observable.subscribe(new AConsumerS119S0100000_32((Function1) onNext, 12), new AConsumerS119S0100000_32((Function1) AFLambdaS377S0000000_19.get$arr$(45), 12));
    }

    public static final <T> Disposable LJIIIIZZ(Single<T> single, Function1<? super T, Unit> onNext) {
        Intrinsics.checkNotNullParameter(single, "<this>");
        Intrinsics.checkNotNullParameter(onNext, "onNext");
        Disposable disposableSubscribe = single.subscribe(new AConsumerS119S0100000_32((Function1) onNext, 12), new AConsumerS119S0100000_32((Function1) AFLambdaS377S0000000_19.get$arr$(45), 12));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    public static final Disposable LJIIIZ(C1630320sPz c1630320sPz, Function1 onNext) {
        Intrinsics.checkNotNullParameter(c1630320sPz, "<this>");
        Intrinsics.checkNotNullParameter(onNext, "onNext");
        return c1630320sPz.subscribe(new AConsumerS119S0100000_32(onNext, 12), new AConsumerS119S0100000_32((Function1) AFLambdaS377S0000000_19.get$arr$(45), 12));
    }

    public static final <T> Observable<T> asObservable(final DataCenter dataCenter, final String key, final boolean z) {
        Intrinsics.checkNotNullParameter(dataCenter, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        final AFLambdaS419S0000000_6 aFLambdaS419S0000000_6 = AFLambdaS419S0000000_6.get$arr$(0);
        Observable<T> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0ohM
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Object> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                final AObjectS64S0200000_2 aObjectS64S0200000_2 = new AObjectS64S0200000_2(emitter, aFLambdaS419S0000000_6, 2);
                dataCenter.observeForever(key, aObjectS64S0200000_2, z);
                final DataCenter dataCenter2 = dataCenter;
                emitter.setCancellable(new InterfaceC1630620sQT() { // from class: X.0ohN
                    @Override // X.InterfaceC1630620sQT
                    public final void cancel() {
                        dataCenter2.removeObserver(aObjectS64S0200000_2);
                    }
                });
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public static final <T> Disposable LJIIJ(Observable<T> observable, String tag, Function1<? super T, Unit> onNext) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(onNext, "onNext");
        return observable.subscribe(new AConsumerS119S0100000_32((Function1) onNext, 12), new AConsumerS119S0100000_32((Function1) new ALambdaS53S1000000_2(tag, 0), 12));
    }

    public static final <T> Disposable LJIIJJI(Single<T> single, String tag, Function1<? super T, Unit> onNext) {
        Intrinsics.checkNotNullParameter(single, "<this>");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(onNext, "onNext");
        Disposable disposableSubscribe = single.subscribe(new AConsumerS119S0100000_32((Function1) onNext, 12), new AConsumerS119S0100000_32((Function1) new ALambdaS53S1000000_2(tag, 0), 12));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    public static final <T> Disposable subscribeOnErrorTrace(Maybe<T> maybe, String tag, Function1<? super T, Unit> onNext) {
        Intrinsics.checkNotNullParameter(maybe, "<this>");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(onNext, "onNext");
        return maybe.subscribe(new AConsumerS119S0100000_32((Function1) onNext, 12), new AConsumerS119S0100000_32((Function1) new ALambdaS53S1000000_2(tag, 0), 12));
    }
}
