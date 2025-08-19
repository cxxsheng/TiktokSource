package X;

import com.google.gson.annotations.Expose;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0i97, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235460i97 {

    @Expose
    public final String LIZ;

    @Expose
    public final int LIZIZ;

    @Expose
    public final String LIZJ;
    public long LIZLLL;
    public final long LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1235460i97) {
            return CheckNpe.checkEqual(((C1235460i97) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TraceVerifierResult:%s,%s,%s,%s,%s", LIZ());
    }

    public C1235460i97(String str, int i, long j, String str2, int i2) {
        long j2;
        if ((i2 & 8) != 0) {
            j2 = -1;
        } else {
            j2 = 0;
        }
        j = (i2 & 16) != 0 ? -1L : j;
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
        this.LIZLLL = j2;
        this.LJ = j;
    }
}
