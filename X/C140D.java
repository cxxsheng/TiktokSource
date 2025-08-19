package X;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.140D, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C140D<K, V> {
    public final int LIZ;
    public final Map<K, C140E<K, V>> LIZIZ;
    public final C140E<K, V> LIZJ;
    public final C140E<K, V> LIZLLL;

    public C140D(int i) {
        this.LIZ = i;
        this.LIZIZ = new ConcurrentHashMap(i);
        C140E<K, V> c140e = new C140E<>(null, null);
        this.LIZJ = c140e;
        C140E<K, V> c140e2 = new C140E<>(null, null);
        this.LIZLLL = c140e2;
        c140e.LIZLLL = c140e2;
        c140e2.LIZJ = c140e;
    }
}
