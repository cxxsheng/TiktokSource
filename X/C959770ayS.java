package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ayS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959770ayS {
    public final int LIZ;
    public final boolean LIZIZ = false;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959770ayS) {
            return CheckNpe.checkEqual(((C959770ayS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AggregatedRepoConfig:%s,%s,%s", LIZ());
    }

    public C959770ayS(int i, int i2) {
        this.LIZ = i;
        this.LIZJ = i2;
    }
}
