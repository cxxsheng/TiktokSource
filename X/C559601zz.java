package X;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* renamed from: X.01zz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C559601zz<T> extends WeakReference<T> {
    public C559601zz(T t2) {
        super(t2);
    }

    public final boolean equals(Object obj) {
        T t2;
        if (!(obj instanceof C559601zz) || (t2 = get()) == null) {
            return false;
        }
        return t2.equals(((Reference) obj).get());
    }
}
