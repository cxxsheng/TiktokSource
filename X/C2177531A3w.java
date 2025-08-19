package X;

import rx.internal.util.atomic.LinkedQueueNode;
import sun.misc.Unsafe;

/* renamed from: X.1A3w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final /* synthetic */ class C2177531A3w {
    public static /* synthetic */ boolean LIZ(Unsafe unsafe, Object obj, long j, LinkedQueueNode linkedQueueNode, Object obj2) {
        while (!unsafe.compareAndSwapObject(obj, j, linkedQueueNode, obj2)) {
            if (unsafe.getObject(obj, j) != linkedQueueNode) {
                return false;
            }
        }
        return true;
    }
}
