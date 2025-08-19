package X;

import java.lang.ref.SoftReference;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0NAZ, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NAZ<K, V> {
    public final Map<K, SoftReference<V>> LIZ = new LinkedHashMap();
    public final Map<K, V> LIZIZ = new LinkedHashMap();

    public final synchronized V LIZIZ(K k) {
        V vRemove;
        if (this.LIZ.containsKey(k)) {
            SoftReference<V> softReferenceRemove = this.LIZ.remove(k);
            if (softReferenceRemove != null) {
                vRemove = softReferenceRemove.get();
            } else {
                vRemove = null;
            }
        } else {
            vRemove = this.LIZIZ.remove(k);
        }
        return vRemove;
    }

    public final synchronized V LIZJ(K k) {
        V v;
        if (this.LIZ.containsKey(k)) {
            SoftReference softReference = (SoftReference) ((LinkedHashMap) this.LIZ).get(k);
            if (softReference != null) {
                v = (V) softReference.get();
            } else {
                v = null;
            }
        } else {
            v = (V) ((LinkedHashMap) this.LIZIZ).get(k);
        }
        return v;
    }

    public final synchronized void LIZ(K k, V v) {
        this.LIZ.put(k, new SoftReference<>(v));
    }
}
