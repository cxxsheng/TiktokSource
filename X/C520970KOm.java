package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0KOm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C520970KOm {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;

    public C520970KOm() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C520970KOm) {
            return CheckNpe.checkEqual(((C520970KOm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AbsTask$Stats:%s,%s,%s", LIZ());
    }

    public C520970KOm(int i) {
        this.LIZ = -1L;
        this.LIZIZ = -1L;
        this.LIZJ = -1L;
    }
}
