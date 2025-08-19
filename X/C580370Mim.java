package X;

import Y.ACallableS51S0300000_13;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mim, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C580370Mim<T> implements InterfaceC2397151Ily<T, T> {
    public void LIZIZ(T t2, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
    }

    @Override // X.InterfaceC2397151Ily
    public final Observable<T> LIZ(T t2, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        Observable observableFromCallable = Observable.fromCallable(new ACallableS51S0300000_13(this, t2, shareContext, 1));
        Scheduler schedulerTrampoline = Schedulers.trampoline();
        Intrinsics.checkNotNullExpressionValue(schedulerTrampoline, "trampoline(...)");
        Observable<T> observableSubscribeOn = observableFromCallable.subscribeOn(schedulerTrampoline);
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }
}
