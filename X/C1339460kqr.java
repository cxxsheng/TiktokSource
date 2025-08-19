package X;

import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0kqr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1339460kqr implements AutoCloseable {
    public final ConcurrentLinkedQueue<Function0<Unit>> a = new ConcurrentLinkedQueue<>();

    @Override // java.lang.AutoCloseable
    public final void close() {
        while (!this.a.isEmpty()) {
            Function0<Unit> function0Poll = this.a.poll();
            if (function0Poll != null) {
                function0Poll.invoke();
            }
        }
    }
}
