package X;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* renamed from: X.1GGQ, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1GGQ<K, V> extends C1GGJ<K, V> {
    public C1GGV<K, V> a = this;
    public C1GGV<K, V> b = this;

    @Override // X.C1GGJ, X.C1GGV
    public final long getAccessTime() {
        return Long.MAX_VALUE;
    }

    @Override // X.C1GGJ, X.C1GGV
    public final void setAccessTime(long j) {
    }

    @Override // X.C1GGJ, X.C1GGV
    public final C1GGV<K, V> getNextInAccessQueue() {
        return this.a;
    }

    @Override // X.C1GGJ, X.C1GGV
    public final C1GGV<K, V> getPreviousInAccessQueue() {
        return this.b;
    }

    @Override // X.C1GGJ, X.C1GGV
    public final void setNextInAccessQueue(C1GGV<K, V> c1ggv) {
        this.a = c1ggv;
    }

    @Override // X.C1GGJ, X.C1GGV
    public final void setPreviousInAccessQueue(C1GGV<K, V> c1ggv) {
        this.b = c1ggv;
    }
}
