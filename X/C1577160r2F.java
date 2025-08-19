package X;

import java.util.Comparator;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r2F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1577160r2F<T> implements Comparator {
    public static final C1577160r2F<T> a = new C1577160r2F<>();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Queue queue = (Queue) obj;
        Queue queue2 = (Queue) obj2;
        if (queue.peek() == null) {
            return 1;
        }
        if (queue2.peek() == null) {
            return -1;
        }
        long jLongValue = ((AbstractC1587520rIx) queue.peek()).LJIIZILJ().longValue();
        Long lLJIIZILJ = ((AbstractC1587520rIx) queue2.peek()).LJIIZILJ();
        Intrinsics.checkNotNullExpressionValue(lLJIIZILJ, "getMessageReceiveTime(...)");
        return (int) (jLongValue - lLJIIZILJ.longValue());
    }
}
