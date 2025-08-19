package X;

import android.util.LruCache;

/* renamed from: X.0vAC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1735850vAC<K, V> extends LruCache<K, V> {
    public InterfaceC1735860vAD<K, V> LIZ;

    public C1735850vAC(int i) {
        super(i);
    }

    @Override // android.util.LruCache
    public final void entryRemoved(boolean z, K k, V v, V v2) {
        InterfaceC1735860vAD<K, V> interfaceC1735860vAD;
        super.entryRemoved(z, k, v, v2);
        if (z && (interfaceC1735860vAD = this.LIZ) != null) {
            interfaceC1735860vAD.LIZ(k, v, v2);
        }
    }
}
