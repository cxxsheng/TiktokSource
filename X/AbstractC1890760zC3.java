package X;

import java.util.HashSet;
import java.util.Set;

/* renamed from: X.0zC3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1890760zC3<T> implements C0FOP<T> {
    public final Set<T> LIZ = new HashSet();
    public final C1891170zCi<T> LIZIZ = new C1891170zCi<>();

    @Override // X.C0FOP
    public T pop() {
        T tRemoveFromEnd = this.LIZIZ.removeFromEnd();
        if (tRemoveFromEnd != null) {
            synchronized (this) {
                ((HashSet) this.LIZ).remove(tRemoveFromEnd);
            }
            return tRemoveFromEnd;
        }
        return tRemoveFromEnd;
    }

    @Override // X.C0FOP
    public T get(int i) {
        T tAcquire = this.LIZIZ.acquire(i);
        if (tAcquire != null) {
            synchronized (this) {
                ((HashSet) this.LIZ).remove(tAcquire);
            }
            return tAcquire;
        }
        return tAcquire;
    }

    @Override // X.C0FOP
    public void put(T t2) {
        boolean zAdd;
        synchronized (this) {
            zAdd = ((HashSet) this.LIZ).add(t2);
        }
        if (zAdd) {
            this.LIZIZ.release(((C1890750zC2) this).getSize(t2), t2);
        }
    }
}
