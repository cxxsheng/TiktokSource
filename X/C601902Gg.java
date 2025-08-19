package X;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* renamed from: X.02Gg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C601902Gg<K> extends WeakReference<K> {
    public final int hashCode() {
        return 0;
    }

    public final String toString() {
        return String.valueOf(get());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C601902Gg) {
            if (((Reference) obj).get() == get()) {
                return true;
            }
            return false;
        }
        return obj.equals(this);
    }
}
