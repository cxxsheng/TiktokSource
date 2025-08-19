package X;

import com.google.gson.annotations.Expose;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0i95, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235440i95 {

    @Expose
    public final String LIZ;

    @Expose
    public final String LIZIZ;

    @Expose
    public final String LIZJ;
    public long LIZLLL;
    public final long LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1235440i95) {
            return CheckNpe.checkEqual(((C1235440i95) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HybridTrafficResult:%s,%s,%s,%s,%s", LIZ());
    }

    public C1235440i95(String str, String str2, String str3, long j, int i) {
        long j2;
        str = (i & 1) != 0 ? "pass" : str;
        str2 = (i & 2) != 0 ? "" : str2;
        if ((i & 8) != 0) {
            j2 = -1;
        } else {
            j2 = 0;
        }
        j = (i & 16) != 0 ? -1L : j;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = j2;
        this.LJ = j;
    }
}
