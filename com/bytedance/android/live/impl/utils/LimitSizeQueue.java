package com.bytedance.android.live.impl.utils;

import com.bytedance.android.live.impl.service.FeatureManager;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes16.dex */
public final class LimitSizeQueue<E> extends ConcurrentLinkedQueue<E> {
    public final int limitSize;

    public LimitSizeQueue() {
        this(0, 1, null);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Queue
    public boolean add(E e) {
        return offer(e);
    }

    public LimitSizeQueue(int i) {
        this.limitSize = i;
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.Queue
    public boolean offer(E e) {
        if (super.offer(e)) {
            if (size() > this.limitSize) {
                poll();
                return true;
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LimitSizeQueue(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 1) != 0) {
            FeatureManager.LIZ.getClass();
            i = FeatureManager.LJFF;
        }
        this(i);
    }
}
