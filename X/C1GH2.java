package X;

import com.bytedance.jedi.model.guava.cache.LocalCache;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* renamed from: X.1GH2, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1GH2<K, V> extends WeakReference<K> implements C1GH7<K, V> {
    public final int a;
    public final C1GH7<K, V> b;
    public volatile C1GH4<K, V> c;

    @Override // X.C1GH7
    public final int getHash() {
        return this.a;
    }

    @Override // X.C1GH7
    public final C1GH7<K, V> getNext() {
        return this.b;
    }

    @Override // X.C1GH7
    public final C1GH4<K, V> getValueReference() {
        return this.c;
    }

    @Override // X.C1GH7
    public long getAccessTime() {
        throw new UnsupportedOperationException();
    }

    @Override // X.C1GH7
    public final K getKey() {
        return get();
    }

    @Override // X.C1GH7
    public C1GH7<K, V> getNextInAccessQueue() {
        throw new UnsupportedOperationException();
    }

    @Override // X.C1GH7
    public C1GH7<K, V> getNextInWriteQueue() {
        throw new UnsupportedOperationException();
    }

    @Override // X.C1GH7
    public C1GH7<K, V> getPreviousInAccessQueue() {
        throw new UnsupportedOperationException();
    }

    @Override // X.C1GH7
    public C1GH7<K, V> getPreviousInWriteQueue() {
        throw new UnsupportedOperationException();
    }

    @Override // X.C1GH7
    public long getWriteTime() {
        throw new UnsupportedOperationException();
    }

    @Override // X.C1GH7
    public final void setValueReference(C1GH4<K, V> c1gh4) {
        this.c = c1gh4;
    }

    @Override // X.C1GH7
    public void setAccessTime(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // X.C1GH7
    public void setNextInAccessQueue(C1GH7<K, V> c1gh7) {
        throw new UnsupportedOperationException();
    }

    @Override // X.C1GH7
    public void setNextInWriteQueue(C1GH7<K, V> c1gh7) {
        throw new UnsupportedOperationException();
    }

    @Override // X.C1GH7
    public void setPreviousInAccessQueue(C1GH7<K, V> c1gh7) {
        throw new UnsupportedOperationException();
    }

    @Override // X.C1GH7
    public void setPreviousInWriteQueue(C1GH7<K, V> c1gh7) {
        throw new UnsupportedOperationException();
    }

    @Override // X.C1GH7
    public void setWriteTime(long j) {
        throw new UnsupportedOperationException();
    }

    public C1GH2(int i, C1GH7 c1gh7, Object obj, ReferenceQueue referenceQueue) {
        super(obj, referenceQueue);
        this.c = LocalCache.v;
        this.a = i;
        this.b = c1gh7;
    }
}
