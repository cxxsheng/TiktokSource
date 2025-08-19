package X;

import java.util.Collections;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;

/* renamed from: X.0sio, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1641990sio {
    public static final <T> List<T> LIZIZ(Iterable<? extends T> iterable, Iterable<? extends T> other) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        List<T> mutableList = CollectionsKt___CollectionsKt.toMutableList(iterable);
        mutableList.removeAll(CollectionsKt___CollectionsKt.intersect(mutableList, CollectionsKt___CollectionsKt.toSet(other)));
        return mutableList;
    }

    public static final void LIZ(int i, int i2, List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (i == i2) {
            return;
        }
        IntProgression intProgressionFromClosedRange = IntProgression.Companion.fromClosedRange(i, i2, Intrinsics.compare(i2, i));
        int first = intProgressionFromClosedRange.getFirst();
        int last = intProgressionFromClosedRange.getLast();
        int step = intProgressionFromClosedRange.getStep();
        if (step > 0) {
            if (first > last) {
                return;
            }
        } else if (step >= 0 || last > first) {
            return;
        }
        while (true) {
            Collections.swap(list, i, first);
            if (first == last) {
                return;
            }
            i = first;
            first += step;
        }
    }
}
