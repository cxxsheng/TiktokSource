package X;

import rx.internal.operators.OperatorReplay;

/* renamed from: X.1H8m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public interface InterfaceC2357091H8m<T> {
    void complete();

    void error(Throwable th);

    void next(T t2);

    void replay(OperatorReplay.InnerProducer<T> innerProducer);
}
