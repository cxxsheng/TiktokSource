package X;

import io.reactivex.disposables.Disposable;

/* renamed from: X.0sOS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1629370sOS<T> {
    void onComplete();

    void onError(Throwable th);

    void onSubscribe(Disposable disposable);

    void onSuccess(T t2);
}
