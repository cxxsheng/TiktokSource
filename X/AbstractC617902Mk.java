package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Mk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC617902Mk<T> {
    public final T LIZ;

    public AbstractC617902Mk() {
        throw null;
    }

    public final int hashCode() {
        T t2 = this.LIZ;
        if (t2 != null) {
            return t2.hashCode();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC617902Mk(Object obj) {
        this.LIZ = obj;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof AbstractC617902Mk) && obj != null && Intrinsics.areEqual(obj.getClass(), getClass())) {
            return Intrinsics.areEqual(this.LIZ, ((AbstractC617902Mk) obj).LIZ);
        }
        return false;
    }
}
