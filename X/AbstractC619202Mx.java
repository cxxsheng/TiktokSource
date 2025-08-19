package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Mx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC619202Mx<T> {
    public final T LIZ;

    public AbstractC619202Mx() {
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
    public AbstractC619202Mx(Object obj) {
        this.LIZ = obj;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof AbstractC619202Mx) && obj != null) {
            AbstractC619202Mx abstractC619202Mx = (AbstractC619202Mx) obj;
            if (!(!Intrinsics.areEqual(abstractC619202Mx.getClass(), getClass()))) {
                return Intrinsics.areEqual(this.LIZ, abstractC619202Mx.LIZ);
            }
            return false;
        }
        return false;
    }
}
