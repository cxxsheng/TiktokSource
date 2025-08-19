package X;

import java.lang.ref.WeakReference;

/* renamed from: X.0pZ1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1520600pZ1<T> implements InterfaceC1520650pZ6<T> {
    public WeakReference<T> LIZ;

    @Override // X.InterfaceC1520650pZ6
    public final T provideInstance() {
        WeakReference<T> weakReference = this.LIZ;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // X.InterfaceC1520650pZ6
    public final void release() {
        WeakReference<T> weakReference = this.LIZ;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.LIZ = null;
    }

    public C1520600pZ1(T t2) {
        WeakReference<T> weakReference;
        if (t2 == null) {
            weakReference = null;
        } else {
            weakReference = new WeakReference<>(t2);
        }
        this.LIZ = weakReference;
    }
}
