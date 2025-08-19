package X;

import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.jvm.JvmStatic;

/* renamed from: X.131M, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C131M {
    @JvmStatic
    public static C131N LIZ() {
        ConcurrentLinkedDeque<C131N> concurrentLinkedDeque = C131N.LIZJ;
        if (!concurrentLinkedDeque.isEmpty()) {
            return concurrentLinkedDeque.getFirst();
        }
        return null;
    }
}
