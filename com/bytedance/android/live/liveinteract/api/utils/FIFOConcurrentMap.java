package com.bytedance.android.live.liveinteract.api.utils;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes7.dex */
public final class FIFOConcurrentMap<K, V> {
    public final boolean clearCacheOptimize;
    public final Map<K, V> map;
    public final int maxSize;
    public final ConcurrentLinkedQueue<K> queue = new ConcurrentLinkedQueue<>();

    public final void clearCache() {
        this.queue.clear();
        this.map.clear();
    }

    public final V remove() {
        K kPoll = this.queue.poll();
        if (kPoll != null) {
            return this.map.remove(kPoll);
        }
        return null;
    }

    public final V get(K k) {
        return this.map.get(k);
    }

    public FIFOConcurrentMap(int i, boolean z) {
        this.maxSize = i;
        this.clearCacheOptimize = z;
        this.map = new ConcurrentHashMap(i, 0.9f);
    }

    public final void put(K k, V v) {
        if (k != null && v != null) {
            if (this.map.size() >= this.maxSize * 0.8f) {
                if (this.clearCacheOptimize) {
                    clearCache();
                } else {
                    remove();
                }
                this.map.put(k, v);
                this.queue.add(k);
                return;
            }
            this.map.put(k, v);
            this.queue.add(k);
        }
    }
}
