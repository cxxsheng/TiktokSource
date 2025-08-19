package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1Bpw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221251Bpw {
    public final int LIZ;
    public final long LIZIZ = 0;
    public final int LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final C1919810zwu LJI;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Long.valueOf(this.LJFF), this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2221251Bpw) {
            return CheckNpe.checkEqual(((C2221251Bpw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GkFSChunkTidyInfo:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C2221251Bpw(int i, int i2, long j, long j2, long j3, C1919810zwu c1919810zwu) {
        this.LIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = j3;
        this.LJI = c1919810zwu;
    }
}
