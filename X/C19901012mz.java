package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.12mz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19901012mz {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;

    public C19901012mz() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19901012mz) {
            return CheckNpe.checkEqual(((C19901012mz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SmartCDNRankServiceImpl$QualityReportData:%s,%s,%s", LIZ());
    }

    public C19901012mz(int i) {
        this.LIZ = 0;
        this.LIZIZ = 0;
        this.LIZJ = 0;
    }
}
