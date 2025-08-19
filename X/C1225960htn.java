package X;

import android.util.LruCache;
import java.util.Map;

/* renamed from: X.0htn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1225960htn<K> {
    public static final Object LIZIZ = new Object();
    public final LruCache<K, Object> LIZ;

    public final Map<K, Object> LIZIZ() {
        return this.LIZ.snapshot();
    }

    public final void LIZ(K k) {
        this.LIZ.put(k, LIZIZ);
    }

    public C1225960htn(int i) {
        this.LIZ = new LruCache<>(i);
    }
}
