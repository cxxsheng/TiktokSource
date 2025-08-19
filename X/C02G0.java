package X;

import java.util.HashMap;

/* renamed from: X.02G0, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02G0<K, V> {
    public final HashMap<K, V> LIZ = new HashMap<>();

    public final <T> T LIZ(K k) {
        V v = this.LIZ.get(k);
        if (v != null) {
            return v;
        }
        return null;
    }
}
