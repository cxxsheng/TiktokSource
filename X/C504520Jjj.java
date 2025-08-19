package X;

import io.reactivex.ObservableEmitter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jjj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C504520Jjj {
    public static final <T> void LIZ(ObservableEmitter<T> observableEmitter) {
        Intrinsics.checkNotNullParameter(observableEmitter, "<this>");
        if (!observableEmitter.isDisposed()) {
            observableEmitter.onComplete();
        }
    }

    public static final <T> void LIZIZ(ObservableEmitter<T> observableEmitter, T t2) {
        Intrinsics.checkNotNullParameter(observableEmitter, "<this>");
        Intrinsics.checkNotNullParameter(t2, "t");
        if (!observableEmitter.isDisposed()) {
            observableEmitter.onNext(t2);
        }
    }
}
