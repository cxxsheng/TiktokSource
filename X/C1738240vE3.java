package X;

import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vE3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1738240vE3 {
    public static C1738210vE0 LIZ(String eventName) {
        C1738210vE0 c1738210vE0Poll;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ConcurrentLinkedDeque<C1738210vE0> concurrentLinkedDeque = C1738210vE0.LIZLLL;
        synchronized (concurrentLinkedDeque) {
            c1738210vE0Poll = concurrentLinkedDeque.poll();
            if (c1738210vE0Poll == null) {
                c1738210vE0Poll = new C1738210vE0();
            }
        }
        c1738210vE0Poll.LIZ = eventName;
        c1738210vE0Poll.LIZIZ = System.nanoTime();
        return c1738210vE0Poll;
    }
}
