package X;

import com.bytedance.android.gamecp.common.ui.popup.manager.LivePopupInfo;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS445S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s4E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1616830s4E<T> extends AbstractC1608040rq3<T> implements Observer<T> {
    public final Function2<T, T, T> a;
    public final PublishSubject<T> b;
    public T c;

    @Override // io.reactivex.Observer
    public final void onComplete() {
        this.b.onComplete();
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.b.onError(p0);
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.b.onSubscribe(p0);
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.b.subscribe(observer);
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        T tInvoke = this.a.invoke(this.c, t2);
        if (tInvoke != null) {
            this.c = tInvoke;
            this.b.onNext(tInvoke);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1616830s4E(LivePopupInfo.State initialValue) {
        AFLambdaS445S0000000_32 onChange = AFLambdaS445S0000000_32.get$arr$(0);
        Intrinsics.checkNotNullParameter(initialValue, "initialValue");
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        PublishSubject<T> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.a = onChange;
        this.b = publishSubjectCreate;
        this.c = initialValue;
    }
}
