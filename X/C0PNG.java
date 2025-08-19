package X;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PNG, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PNG<E> {
    public final int LIZ = 8;
    public final ConcurrentLinkedQueue<E> LIZIZ = new ConcurrentLinkedQueue<>();
    public final AtomicInteger LIZJ = new AtomicInteger(0);

    public final String toString() {
        String string = this.LIZIZ.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
