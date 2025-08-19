package com.bytedance.android.annie.xbridge.mix;

import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class FixedSizeDeque<E> extends LinkedList<E> {
    public final int maxSize;
    public final Function1<E, Unit> removeAction;

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.LinkedList, java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final /* bridge */ E remove(int i) {
        return (E) removeAt(i);
    }

    public /* bridge */ Object removeAt(int i) {
        return super.remove(i);
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque, java.util.Queue
    public boolean add(E e) {
        if (size() >= this.maxSize) {
            E eRemoveFirst = removeFirst();
            Function1<E, Unit> function1 = this.removeAction;
            if (function1 != null) {
                function1.invoke(eRemoveFirst);
            }
        }
        return super.add(e);
    }

    @Override // java.util.LinkedList, java.util.Deque
    public void addLast(E e) {
        if (size() >= this.maxSize) {
            E eRemoveFirst = removeFirst();
            Function1<E, Unit> function1 = this.removeAction;
            if (function1 != null) {
                function1.invoke(eRemoveFirst);
            }
        }
        super.addLast(e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FixedSizeDeque(int i, Function1<? super E, Unit> function1) {
        this.maxSize = i;
        this.removeAction = function1;
    }
}
