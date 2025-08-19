package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.02NH, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02NH<K, V> {
    public final LinkedHashMap<K, V> LIZ;
    public int LIZIZ;
    public final int LIZJ;

    public final synchronized void LIZ() {
        LIZJ(-1);
    }

    public final synchronized String toString() {
        return String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.LIZJ), 0, 0, 0);
    }

    public C02NH(int i) {
        if (i > 0) {
            this.LIZJ = i;
            this.LIZ = new LinkedHashMap<>(0, 0.75f, false);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    public final void LIZJ(int i) {
        Map.Entry<K, V> next;
        while (this.LIZIZ > i && !this.LIZ.isEmpty() && (next = this.LIZ.entrySet().iterator().next()) != null) {
            K key = next.getKey();
            next.getValue();
            this.LIZ.remove(key);
            this.LIZIZ--;
        }
        if (this.LIZIZ >= 0 && (!this.LIZ.isEmpty() || this.LIZIZ == 0)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C02NH.class.getName());
        sb.append(".sizeOf() is reporting inconsistent results!");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public final synchronized void LIZIZ(Object obj, C454320Hkx c454320Hkx) {
        if (obj != null) {
            this.LIZIZ++;
            if (this.LIZ.put(obj, c454320Hkx) != null) {
                this.LIZIZ--;
            }
            LIZJ(this.LIZJ);
        } else {
            throw new NullPointerException("key == null || value == null");
        }
    }
}
