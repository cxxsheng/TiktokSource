package X;

import io.reactivex.SingleEmitter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yxj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1881880yxj {
    public static final <T> void LIZ(SingleEmitter<T> singleEmitter, Throwable throwable) {
        Intrinsics.checkNotNullParameter(singleEmitter, "<this>");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (singleEmitter.isDisposed()) {
            return;
        }
        singleEmitter.onError(throwable);
    }

    public static final <T> void LIZIZ(SingleEmitter<T> singleEmitter, T result) {
        Intrinsics.checkNotNullParameter(singleEmitter, "<this>");
        Intrinsics.checkNotNullParameter(result, "result");
        if (singleEmitter.isDisposed()) {
            return;
        }
        singleEmitter.onSuccess(result);
    }
}
