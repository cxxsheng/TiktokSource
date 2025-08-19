package X;

import android.util.LruCache;

/* renamed from: X.02lQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C724102lQ<K, V> extends LruCache<K, V> {
    public InterfaceC724602lV<K, V> LIZ;
    public boolean LIZIZ;

    public C724102lQ() {
        super(1000);
    }

    @Override // android.util.LruCache
    public final void entryRemoved(boolean z, K k, V v, V v2) {
        InterfaceC724602lV<K, V> interfaceC724602lV;
        super.entryRemoved(z, k, v, v2);
        if (v2 == null && z && !this.LIZIZ && (interfaceC724602lV = this.LIZ) != null) {
            interfaceC724602lV.LIZ(k, v);
        }
    }
}
