package X;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* renamed from: X.1GGP, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1GGP<K, V> extends C1GGJ<K, V> {
    public C1GGV<K, V> a = this;
    public C1GGV<K, V> b = this;

    @Override // X.C1GGJ, X.C1GGV
    public final long getWriteTime() {
        return Long.MAX_VALUE;
    }

    @Override // X.C1GGJ, X.C1GGV
    public final void setWriteTime(long j) {
    }

    @Override // X.C1GGJ, X.C1GGV
    public final C1GGV<K, V> getNextInWriteQueue() {
        return this.a;
    }

    @Override // X.C1GGJ, X.C1GGV
    public final C1GGV<K, V> getPreviousInWriteQueue() {
        return this.b;
    }

    @Override // X.C1GGJ, X.C1GGV
    public final void setNextInWriteQueue(C1GGV<K, V> c1ggv) {
        this.a = c1ggv;
    }

    @Override // X.C1GGJ, X.C1GGV
    public final void setPreviousInWriteQueue(C1GGV<K, V> c1ggv) {
        this.b = c1ggv;
    }
}
