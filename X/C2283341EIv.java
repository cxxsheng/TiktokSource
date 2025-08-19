package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1EIv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2283341EIv<T> {
    public T LIZ;
    public T LIZIZ;
    public T LIZJ;
    public T LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2283341EIv) {
            return CheckNpe.checkEqual(((C2283341EIv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Rect:%s,%s,%s,%s", LIZ());
    }

    public C2283341EIv(T t2, T t3, T t4, T t5) {
        this.LIZ = t2;
        this.LIZIZ = t3;
        this.LIZJ = t4;
        this.LIZLLL = t5;
    }
}
