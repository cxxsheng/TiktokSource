package X;

import com.google.gson.annotations.Expose;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0i96, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235450i96 {

    @Expose
    public final String LIZ;

    @Expose
    public final String LIZIZ;

    @Expose
    public final long LIZJ;

    @Expose
    public final String LIZLLL;

    @Expose
    public final String LJ;

    @Expose
    public final String LJFF;
    public long LJI;
    public final long LJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF, Long.valueOf(this.LJI), Long.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1235450i96) {
            return CheckNpe.checkEqual(((C1235450i96) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TrafficResult:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1235450i96(String str, String str2, long j, String str3, String str4, String str5, long j2, int i) {
        long j3;
        str2 = (i & 2) != 0 ? null : str2;
        str4 = (i & 16) != 0 ? "none" : str4;
        str5 = (i & 32) != 0 ? "pass" : str5;
        if ((i & 64) != 0) {
            j3 = -1;
        } else {
            j3 = 0;
        }
        j2 = (i & 128) != 0 ? -1L : j2;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = j;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = j3;
        this.LJII = j2;
    }
}
