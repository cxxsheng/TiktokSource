package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.114i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194833114i {
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final int LIZLLL = 30;
    public final int LJ;
    public final int LJFF;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C194833114i) {
            return CheckNpe.checkEqual(((C194833114i) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LikeUserListRequestParams:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C194833114i(long j, int i, long j2, int i2, long j3) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LJ = i;
        this.LJFF = i2;
    }
}
