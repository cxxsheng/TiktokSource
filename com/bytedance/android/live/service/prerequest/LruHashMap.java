package com.bytedance.android.live.service.prerequest;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class LruHashMap<K, V> extends LinkedHashMap<K, V> {
    public final int capacity;

    public LruHashMap(int i) {
        super(i, 0.75f, true);
        this.capacity = i;
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry entry) {
        if (size() > this.capacity) {
            return true;
        }
        return false;
    }
}
