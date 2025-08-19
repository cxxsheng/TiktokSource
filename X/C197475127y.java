package X;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.127y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197475127y {
    public final Queue<Function0<Unit>> LIZ = new ConcurrentLinkedQueue();

    public final void finalize() {
        ((ConcurrentLinkedQueue) this.LIZ).clear();
    }
}
