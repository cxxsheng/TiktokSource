package X;

import com.bytedance.android.live.core.utils.rxutils.autodispose.AutoDisposingObserverImpl;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;

/* renamed from: X.0sRj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631400sRj<T> extends Observable<T> {
    public final ObservableSource<T> a;
    public final CompletableSource b;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.a.subscribe(new AutoDisposingObserverImpl(this.b, observer));
    }

    public C1631400sRj(CompletableSource completableSource, Observable observable) {
        this.a = observable;
        this.b = completableSource;
    }
}
