package com.bytedance.android.gamecp.base.cache;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;

/* loaded from: classes.dex */
public class LruCache<K, V> {
    public Map<K, V> map;
    public int maxMemorySize;
    public int memorySize;

    public LruCache() {
        this(8);
    }

    public final synchronized String toString() {
        if (this.map == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<K, V> entry : this.map.entrySet()) {
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        sb.append("maxMemory=");
        sb.append(this.maxMemorySize);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append("memorySize=");
        sb.append(this.memorySize);
        return sb.toString();
    }

    public final void LIZ(K k) {
        if (this.map == null) {
            return;
        }
        synchronized (this) {
            if (this.map.remove(k) != null) {
                this.memorySize--;
            }
        }
    }

    public final V LIZIZ(K k) {
        if (this.map == null) {
            return null;
        }
        synchronized (this) {
            V v = this.map.get(k);
            if (v == null) {
                return null;
            }
            return v;
        }
    }

    public LruCache(int i) {
        if (i > 0) {
            try {
                this.map = new LruHashMap(i);
                this.maxMemorySize = i;
                return;
            } catch (OutOfMemoryError e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.ba.ca.LruCache", "<i", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                this.map = new LruHashMap(10);
                this.maxMemorySize = 10;
                return;
            }
        }
        throw new IllegalArgumentException("capacity <= 0");
    }

    public final void LIZLLL(int i) {
        Map<K, V> map;
        while (this.memorySize > i && (map = this.map) != null && !map.isEmpty()) {
            if (this.memorySize >= 0 && (!this.map.isEmpty() || this.memorySize == 0)) {
                Map.Entry<K, V> next = this.map.entrySet().iterator().next();
                this.map.remove(next.getKey());
                int i2 = this.memorySize;
                next.getValue();
                this.memorySize = i2 - 1;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(LruCache.class.getName());
                sb.append(".getValueSize() is reporting inconsistent results");
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
        }
    }

    public final void LIZJ(K k, V v) {
        if (this.map == null) {
            return;
        }
        synchronized (this) {
            V vPut = this.map.put(k, v);
            int i = this.memorySize + 1;
            this.memorySize = i;
            if (vPut != null) {
                this.memorySize = i - 1;
            }
            LIZLLL(this.maxMemorySize);
        }
    }
}
