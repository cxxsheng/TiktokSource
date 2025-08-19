package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;

/* renamed from: X.0Zue, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC918970Zue<T> {
    Disposable LIZ(Consumer<? super T> consumer);

    Disposable LIZIZ();

    Disposable LIZJ(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2);

    Disposable LIZLLL(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2, Action action);

    void subscribe(Observer<? super T> observer);
}
