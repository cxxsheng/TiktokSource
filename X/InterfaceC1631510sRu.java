package X;

import org.reactivestreams.Subscription;

/* renamed from: X.0sRu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1631510sRu<T> {
    void onComplete();

    void onError(Throwable th);

    void onNext(T t2);

    void onSubscribe(Subscription subscription);
}
