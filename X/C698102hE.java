package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.dispatchersdk.httpdns.DnsRecord;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.02hE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C698102hE<K, V> {
    public final Map<K, V> LIZ = Collections.synchronizedMap(new LinkedHashMap(0, 0.75f, true));
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    public final synchronized Map<K, V> LIZJ() {
        return this.LIZ;
    }

    public final synchronized void LIZ() {
        LJFF(-1);
    }

    public final synchronized String toString() {
        int i;
        int i2 = this.LIZJ;
        int i3 = this.LIZLLL + i2;
        if (i3 != 0) {
            i = (i2 * 100) / i3;
        } else {
            i = 0;
        }
        return String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", 100, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(i));
    }

    public final synchronized void LJ(Object obj) {
        if (obj != null) {
            if (this.LIZ.remove(obj) != null) {
                this.LIZIZ--;
            }
        } else {
            throw new NullPointerException("key == null");
        }
    }

    public final synchronized V LIZIZ(K k) {
        if (k != null) {
            V v = this.LIZ.get(k);
            if (v != null) {
                this.LIZJ++;
                return v;
            }
            this.LIZLLL++;
            return null;
        }
        throw new NullPointerException("key == null");
    }

    public final void LJFF(int i) {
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
        sb.append(C698102hE.class.getName());
        sb.append(".sizeOf() is reporting inconsistent results!");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public final synchronized void LIZLLL(Object obj, DnsRecord dnsRecord) {
        if (obj != null) {
            this.LIZIZ++;
            if (this.LIZ.put(obj, dnsRecord) != null) {
                this.LIZIZ--;
            }
            LJFF(100);
        } else {
            throw new NullPointerException("key == null || value == null");
        }
    }
}
