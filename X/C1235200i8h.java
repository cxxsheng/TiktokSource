package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0i8h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235200i8h<T> {
    public final long LIZ;
    public final T LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1235200i8h) {
            return CheckNpe.checkEqual(((C1235200i8h) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Response:%s,%s", LIZ());
    }

    public C1235200i8h(long j, T t2) {
        this.LIZ = j;
        this.LIZIZ = t2;
    }
}
