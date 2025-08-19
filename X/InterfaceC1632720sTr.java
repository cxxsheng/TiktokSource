package X;

import io.reactivex.internal.operators.observable.ObservableReplay;

/* renamed from: X.0sTr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1632720sTr<T> {
    void complete();

    void error(Throwable th);

    void next(T t2);

    void replay(ObservableReplay.InnerDisposable<T> innerDisposable);
}
