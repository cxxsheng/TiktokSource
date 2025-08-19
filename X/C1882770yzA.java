package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0yzA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1882770yzA {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1882770yzA) {
            return CheckNpe.checkEqual(((C1882770yzA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FileMetaInfoQueryManager$ReadMetaInfoConfig:%s,%s,%s", LIZ());
    }

    public C1882770yzA() {
        this(true, false, false);
    }

    public C1882770yzA(boolean z, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
    }
}
