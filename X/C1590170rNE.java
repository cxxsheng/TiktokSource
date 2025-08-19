package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0rNE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1590170rNE {
    public static final <T> List<T> LIZJ(Queue<T> queue, Function1<? super T, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(queue, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = queue.iterator();
        while (it.hasNext()) {
            T next = it.next();
            if (predicate.invoke(next).booleanValue()) {
                break;
            }
            it.remove();
            arrayList.add(next);
        }
        return arrayList;
    }

    public static final <T> List<T> LIZLLL(Queue<T> queue, Function1<? super T, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(queue, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = queue.iterator();
        while (it.hasNext()) {
            T next = it.next();
            if (predicate.invoke(next).booleanValue()) {
                it.remove();
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public static final int LIZIZ(int i, List pollList, Queue queue) {
        Intrinsics.checkNotNullParameter(queue, "<this>");
        Intrinsics.checkNotNullParameter(pollList, "pollList");
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i, queue.size());
        if (iCoerceAtMost > 0) {
            int i2 = 0;
            do {
                Object objPoll = queue.poll();
                if (objPoll != null) {
                    ((ArrayList) pollList).add(objPoll);
                }
                i2++;
            } while (i2 < iCoerceAtMost);
        }
        return iCoerceAtMost;
    }

    public static final <T> void LIZ(Queue<T> queue, int i, T t2, Function2<? super T, ? super List<? extends T>, Unit> callback) {
        Intrinsics.checkNotNullParameter(queue, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        queue.add(t2);
        if (queue.size() > i) {
            ArrayList arrayList = new ArrayList();
            int size = queue.size() - i;
            if (size > 0) {
                int i2 = 0;
                do {
                    T tPoll = queue.poll();
                    if (tPoll != null) {
                        arrayList.add(tPoll);
                    }
                    i2++;
                } while (i2 < size);
            }
            callback.invoke(t2, arrayList);
            return;
        }
        callback.invoke(t2, null);
    }
}
