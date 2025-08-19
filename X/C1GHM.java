package X;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* renamed from: X.1GHM, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1GHM<K, V> extends C1GHH<K, V> {
    public C1GH7<K, V> a = this;
    public C1GH7<K, V> b = this;

    @Override // X.C1GHH, X.C1GH7
    public final long getAccessTime() {
        return Long.MAX_VALUE;
    }

    @Override // X.C1GHH, X.C1GH7
    public final void setAccessTime(long j) {
    }

    @Override // X.C1GHH, X.C1GH7
    public final C1GH7<K, V> getNextInAccessQueue() {
        return this.a;
    }

    @Override // X.C1GHH, X.C1GH7
    public final C1GH7<K, V> getPreviousInAccessQueue() {
        return this.b;
    }

    @Override // X.C1GHH, X.C1GH7
    public final void setNextInAccessQueue(C1GH7<K, V> c1gh7) {
        this.a = c1gh7;
    }

    @Override // X.C1GHH, X.C1GH7
    public final void setPreviousInAccessQueue(C1GH7<K, V> c1gh7) {
        this.b = c1gh7;
    }
}
