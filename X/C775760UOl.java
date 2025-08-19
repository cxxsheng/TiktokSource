package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UOl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C775760UOl {
    public final long LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C775760UOl) {
            return CheckNpe.checkEqual(((C775760UOl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PublicScreenStateHelper$Companion$MessageHeatStateConfig:%s,%s,%s", LIZ());
    }

    public C775760UOl(long j, int i, int i2) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
