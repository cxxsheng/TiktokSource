package X;

/* renamed from: X.188C, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C188C<K, V> extends AnonymousClass1886<K, V, K> {
    @Override // java.util.Iterator
    public final K next() {
        int i = this.c + 2;
        this.c = i;
        return (K) this.a[i - 2];
    }
}
