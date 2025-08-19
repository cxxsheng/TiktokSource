package X;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.0Ur1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C789320Ur1<K, V> {
    public final int LIZ;
    public final Map<K, V> LIZJ;
    public final boolean LIZIZ = false;
    public final ConcurrentLinkedQueue<K> LIZLLL = new ConcurrentLinkedQueue<>();

    public C789320Ur1(int i) {
        this.LIZ = i;
        this.LIZJ = new ConcurrentHashMap(i, 0.9f);
    }
}
