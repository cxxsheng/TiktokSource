package X;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1G5T, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G5T<V> {
    public final Map<String, V> LIZ = new ConcurrentHashMap();
    public final Map<String, Map<String, V>> LIZIZ = new ConcurrentHashMap();
    public final Map<String, Map<String, V>> LIZJ = new ConcurrentHashMap();
    public final Map<String, Map<String, Map<String, V>>> LIZLLL = new ConcurrentHashMap();
    public final Object LJ = new Object();
    public final Set<V> LJFF = Collections.newSetFromMap(new IdentityHashMap());
    public final C11JY<C1G5P, V> LJI;

    public final Object LIZ(C1G5Q c1g5q) {
        V vApply = this.LJI.apply(c1g5q);
        synchronized (this.LJ) {
            this.LJFF.add(vApply);
        }
        return vApply;
    }

    public C1G5T(C1G5X c1g5x) {
        this.LJI = c1g5x;
    }
}
