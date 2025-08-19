package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.10Nz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19279610Nz {
    public final int LIZ = 16;
    public final boolean LIZIZ = true;
    public final boolean LIZJ = true;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19279610Nz) {
            return CheckNpe.checkEqual(((C19279610Nz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UpdateCollectTabBean:%s,%s,%s", LIZ());
    }
}
