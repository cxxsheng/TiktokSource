package com.bytedance.android.livesdk.interactivity.common.utils;

import java.util.LinkedList;

/* loaded from: classes27.dex */
public class LimitQueue<E> extends LinkedList<E> {
    public final int limitSize;

    public final int getLimitSize() {
        return this.limitSize;
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ int size() {
        return getSize();
    }

    public void checkLimit() {
        if (size() > this.limitSize) {
            poll();
        }
    }

    public LimitQueue(int i) {
        this.limitSize = i;
    }

    @Override // java.util.LinkedList, java.util.Deque, java.util.Queue
    public boolean offer(E e) {
        return add(e);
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
        if (super.add(e)) {
            checkLimit();
            return true;
        }
        return false;
    }
}
