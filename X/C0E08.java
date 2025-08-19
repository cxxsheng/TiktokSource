package X;

import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E08, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E08<T> {
    public final ArrayDeque<T> LIZ;
    public final Function1<? super T, Unit> LIZIZ;

    public C0E08(ArrayDeque<T> queue, Function1<? super T, Unit> removeCb) {
        Intrinsics.checkNotNullParameter(queue, "queue");
        Intrinsics.checkNotNullParameter(removeCb, "removeCb");
        this.LIZ = queue;
        this.LIZIZ = removeCb;
    }
}
