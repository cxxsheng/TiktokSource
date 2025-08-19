package X;

import io.reactivex.FlowableEmitter;
import io.reactivex.SingleEmitter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LF4, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LF4 {
    public static final <T> FlowableEmitter<T> LIZ(FlowableEmitter<T> flowableEmitter) {
        Intrinsics.checkNotNullParameter(flowableEmitter, "<this>");
        if (!(!flowableEmitter.isCancelled())) {
            return null;
        }
        return flowableEmitter;
    }

    public static final <T> SingleEmitter<T> LIZIZ(SingleEmitter<T> singleEmitter) {
        Intrinsics.checkNotNullParameter(singleEmitter, "<this>");
        if (!(!singleEmitter.isDisposed())) {
            return null;
        }
        return singleEmitter;
    }
}
