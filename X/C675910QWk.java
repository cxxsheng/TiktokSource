package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0QWk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C675910QWk {
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C675910QWk) {
            return CheckNpe.checkEqual(((C675910QWk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VeQRInfoForPicture:%s,%s,%s", LIZ());
    }

    public C675910QWk(long j, long j2, long j3) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
    }
}
