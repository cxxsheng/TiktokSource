package com.bytedance.android.livesdk.interactivity.enteranim.utils;

import Y.AComparatorS812S0100000_32;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS414S0000000_1;

/* loaded from: classes27.dex */
public final class PriorityQueueManager<E> {
    public final TreeMap<Long, Deque<E>> LIZ = new TreeMap<>(new AComparatorS812S0100000_32((Function2) AFLambdaS414S0000000_1.get$arr$(3), 10));

    public final List LIZ(int i) {
        LinkedList linkedList = new LinkedList();
        while (!this.LIZ.isEmpty() && i > 0) {
            Map.Entry<Long, Deque<E>> entryLastEntry = this.LIZ.lastEntry();
            Long key = entryLastEntry.getKey();
            if (key.longValue() >= 90000) {
                break;
            }
            Deque<E> value = entryLastEntry.getValue();
            int iMin = Math.min(value.size(), i);
            for (int i2 = 0; i2 < iMin; i2++) {
                linkedList.add(value.pollFirst());
            }
            if (value.isEmpty()) {
                this.LIZ.remove(key);
            }
            i -= iMin;
        }
        return linkedList;
    }
}
