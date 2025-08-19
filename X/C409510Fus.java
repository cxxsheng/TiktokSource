package X;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0Fus, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409510Fus<T, Y> {
    public final LinkedHashMap<T, Y> cache = new LinkedHashMap<>(100, 0.75f, true);
    public int currentSize = 0;
    public final int initialMaxSize;
    public int maxSize;

    public final void LIZ() {
        int i = this.maxSize;
        synchronized (this) {
            while (this.currentSize > i) {
                Map.Entry<T, Y> next = this.cache.entrySet().iterator().next();
                next.getValue();
                this.currentSize--;
                this.cache.remove(next.getKey());
            }
        }
    }

    public final synchronized Y LIZIZ(T t2) {
        return this.cache.get(t2);
    }

    public C409510Fus(int i) {
        this.initialMaxSize = i;
        this.maxSize = i;
    }

    public final synchronized Y LIZJ(T t2, Y y) {
        if (1 >= this.maxSize) {
            return null;
        }
        Y yPut = this.cache.put(t2, y);
        if (y != null) {
            this.currentSize++;
        }
        if (yPut != null) {
            this.currentSize--;
        }
        LIZ();
        return yPut;
    }
}
