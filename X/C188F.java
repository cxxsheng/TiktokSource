package X;

/* renamed from: X.188F, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C188F<K, V> extends AnonymousClass1886<K, V, V> {
    @Override // java.util.Iterator
    public final V next() {
        int i = this.c + 2;
        this.c = i;
        return (V) this.a[i - 1];
    }
}
