package X;

import com.bytedance.android.live.core.cache.LruHashMap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.02Zh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C651402Zh<K, V> implements InterfaceC2181271AIg<K, V> {
    public Map<K, V> map;
    public int maxMemorySize;
    public int memorySize;

    public C651402Zh() {
        this(8);
    }

    public final synchronized Map<K, V> LIZIZ() {
        return new LinkedHashMap(this.map);
    }

    public final synchronized String toString() {
        StringBuilder sb;
        sb = new StringBuilder();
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

    @Override // X.InterfaceC2181271AIg
    public final void LIZ(K k) {
        synchronized (this) {
            if (this.map.remove(k) != null) {
                this.memorySize--;
            }
        }
    }

    @Override // X.InterfaceC2181271AIg
    public final V get(K k) {
        synchronized (this) {
            V v = this.map.get(k);
            if (v != null) {
                return v;
            }
            return null;
        }
    }

    public C651402Zh(int i) {
        if (i > 0) {
            try {
                this.map = new LruHashMap(i);
                this.maxMemorySize = i;
                return;
            } catch (OutOfMemoryError e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.ca.LruCache", "<i", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                this.map = new LruHashMap(10);
                this.maxMemorySize = 10;
                return;
            }
        }
        throw new IllegalArgumentException("capacity <= 0");
    }

    public final void LIZJ(int i) {
        while (this.memorySize > i && !this.map.isEmpty()) {
            if (this.memorySize >= 0 && (!this.map.isEmpty() || this.memorySize == 0)) {
                Map.Entry<K, V> next = this.map.entrySet().iterator().next();
                this.map.remove(next.getKey());
                int i2 = this.memorySize;
                next.getValue();
                this.memorySize = i2 - 1;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C651402Zh.class.getName());
                sb.append(".getValueSize() is reporting inconsistent results");
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
        }
    }

    @Override // X.InterfaceC2181271AIg
    public final void put(K k, V v) {
        synchronized (this) {
            V vPut = this.map.put(k, v);
            int i = this.memorySize + 1;
            this.memorySize = i;
            if (vPut != null) {
                this.memorySize = i - 1;
            }
            LIZJ(this.maxMemorySize);
        }
    }
}
