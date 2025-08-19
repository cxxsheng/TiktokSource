package X;

import io.reactivex.ObservableEmitter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TiF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C758400TiF {
    public static final void LIZ(ObservableEmitter observableEmitter, AbstractC758630Tic value) {
        Intrinsics.checkNotNullParameter(observableEmitter, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        if (observableEmitter.isDisposed()) {
            return;
        }
        observableEmitter.onNext(value);
    }
}
