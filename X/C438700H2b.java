package X;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* renamed from: X.0H2b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C438700H2b<T> extends WeakReference<T> {
    public final int hashCode() {
        T t2 = get();
        if (t2 != null) {
            return t2.hashCode();
        }
        return 0;
    }

    public C438700H2b(T t2) {
        super(t2);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C438700H2b) || get() != ((Reference) obj).get()) {
            return false;
        }
        return true;
    }
}
