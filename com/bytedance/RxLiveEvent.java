package com.bytedance;

import X.C08VT;
import X.C694510R5y;
import Y.AConsumerS99S0100000_12;
import android.os.Handler;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.RxLiveEvent;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class RxLiveEvent<T> extends C694510R5y<T> {
    public final PublishSubject<T> LIZLLL;
    public T LJ;
    public final Lazy LJFF;

    @Override // X.C705340Rer
    public final T LIZLLL() {
        return this.LJ;
    }

    public RxLiveEvent() {
        PublishSubject<T> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZLLL = publishSubjectCreate;
        this.LJFF = LazyKt__LazyJVMKt.lazy((RxLiveEvent$handler$2) new Function0<Handler>() { // from class: com.bytedance.RxLiveEvent$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "RxLiveEvent$handler$2_invoke");
                return transmitHandler;
            }
        });
    }

    @Override // X.C705340Rer, com.bytedance.als.LiveValue
    public final void LIZ(C08VT<T> c08vt) {
        throw new RuntimeException("user  lifecycleOwner instead");
    }

    @Override // X.C694510R5y
    public final void LJI(T t2) {
        this.LJ = t2;
        PublishSubject<T> publishSubject = this.LIZLLL;
        Intrinsics.checkNotNull(t2);
        publishSubject.onNext(t2);
    }

    @Override // X.C705340Rer
    public final void LJ(C08VT<T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZLLL.subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(observer, 4), 0));
    }

    @Override // X.C694510R5y
    public final void LJFF(final T t2) {
        ((Handler) this.LJFF.getValue()).post(new Runnable(this) { // from class: X.0KoV
            public CallbackRunnable _d_p;
            public final /* synthetic */ RxLiveEvent<T> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJI(t2);
            }
        });
    }

    @Override // X.C705340Rer, com.bytedance.als.LiveValue
    public final void observe(LifecycleOwner lifecycleOwner, C08VT<T> c08vt) {
        if (lifecycleOwner == null || c08vt == null || lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        final Disposable disposableSubscribe = this.LIZLLL.subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(c08vt, 3), 0));
        lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.03Vr
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                disposableSubscribe.dispose();
            }
        });
    }
}
