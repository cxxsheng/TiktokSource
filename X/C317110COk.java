package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0COk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C317110COk {
    public final boolean LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final boolean LIZLLL;
    public final long LJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C317110COk) {
            return CheckNpe.checkEqual(((C317110COk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PkAudienceLogData:%s,%s,%s,%s,%s", LIZ());
    }

    public C317110COk(long j, long j2, boolean z, long j3, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = z2;
        this.LJ = j3;
    }
}
