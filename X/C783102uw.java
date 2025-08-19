package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02uw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C783102uw {
    public final boolean LIZ = false;
    public final int LIZIZ = 0;
    public final int LIZJ = 0;
    public final int LIZLLL = 0;
    public final int LJ = 0;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C783102uw) {
            return CheckNpe.checkEqual(((C783102uw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PaginationConfig:%s,%s,%s,%s,%s", LIZ());
    }
}
