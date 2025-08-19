package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0axq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959390axq {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final double LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Double.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959390axq) {
            return CheckNpe.checkEqual(((C959390axq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIPreloadManager$NextCTRResult:%s,%s,%s", LIZ());
    }

    public C959390axq(boolean z, double d, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = d;
    }
}
