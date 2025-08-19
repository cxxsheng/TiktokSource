package X;

import com.google.common.cache.LocalCache;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* renamed from: X.1GGF, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1GGF<K, V> extends WeakReference<K> implements C1GGV<K, V> {
    public final int a;
    public final C1GGV<K, V> b;
    public volatile C1GG8<K, V> c;

    @Override // X.C1GGV
    public final int getHash() {
        return this.a;
    }

    @Override // X.C1GGV
    public final C1GGV<K, V> getNext() {
        return this.b;
    }

    @Override // X.C1GGV
    public final C1GG8<K, V> getValueReference() {
        return this.c;
    }

    @Override // X.C1GGV
    public long getAccessTime() {
        throw new UnsupportedOperationException();
    }

    @Override // X.C1GGV
    public final K getKey() {
        return get();
    }

    @Override // X.C1GGV
    public C1GGV<K, V> getNextInAccessQueue() {
        throw new UnsupportedOperationException();
    }

    @Override // X.C1GGV
    public C1GGV<K, V> getNextInWriteQueue() {
        throw new UnsupportedOperationException();
    }

    @Override // X.C1GGV
    public C1GGV<K, V> getPreviousInAccessQueue() {
        throw new UnsupportedOperationException();
    }

    @Override // X.C1GGV
    public C1GGV<K, V> getPreviousInWriteQueue() {
        throw new UnsupportedOperationException();
    }

    @Override // X.C1GGV
    public long getWriteTime() {
        throw new UnsupportedOperationException();
    }

    @Override // X.C1GGV
    public final void setValueReference(C1GG8<K, V> c1gg8) {
        this.c = c1gg8;
    }

    @Override // X.C1GGV
    public void setAccessTime(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // X.C1GGV
    public void setNextInAccessQueue(C1GGV<K, V> c1ggv) {
        throw new UnsupportedOperationException();
    }

    @Override // X.C1GGV
    public void setNextInWriteQueue(C1GGV<K, V> c1ggv) {
        throw new UnsupportedOperationException();
    }

    @Override // X.C1GGV
    public void setPreviousInAccessQueue(C1GGV<K, V> c1ggv) {
        throw new UnsupportedOperationException();
    }

    @Override // X.C1GGV
    public void setPreviousInWriteQueue(C1GGV<K, V> c1ggv) {
        throw new UnsupportedOperationException();
    }

    @Override // X.C1GGV
    public void setWriteTime(long j) {
        throw new UnsupportedOperationException();
    }

    public C1GGF(int i, C1GGV c1ggv, Object obj, ReferenceQueue referenceQueue) {
        super(obj, referenceQueue);
        this.c = LocalCache.x;
        this.a = i;
        this.b = c1ggv;
    }
}
