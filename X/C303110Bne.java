package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bne, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C303110Bne<T> implements Observer<T> {
    @Override // io.reactivex.Observer
    public void onComplete() {
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    @Override // io.reactivex.Observer
    public void onNext(T t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
    }
}
