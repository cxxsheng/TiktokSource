package X;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* renamed from: X.04SC, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04SC<T> extends WeakReference<T> {
    public final int hashCode() {
        T t2 = get();
        if (t2 != null) {
            return t2.hashCode();
        }
        return 0;
    }

    public C04SC(T t2) {
        super(t2);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C04SC) || get() != ((Reference) obj).get()) {
            return false;
        }
        return true;
    }
}
