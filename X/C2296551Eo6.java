package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1Eo6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2296551Eo6<T> {
    public T LIZ;
    public T LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2296551Eo6) {
            return CheckNpe.checkEqual(((C2296551Eo6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Size:%s,%s", LIZ());
    }

    public C2296551Eo6(T t2, T t3) {
        this.LIZ = t2;
        this.LIZIZ = t3;
    }
}
