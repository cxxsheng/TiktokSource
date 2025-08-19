package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iMh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243880iMh {
    public final int LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final long LIZLLL;
    public final String LJ;
    public final boolean LJFF;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C1243880iMh() {
        String str = null;
        this(str, 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, str, 0L, 63);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), this.LJ, Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1243880iMh) {
            return CheckNpe.checkEqual(((C1243880iMh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RuleCheckResult:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1243880iMh(String str, int i, boolean z, boolean z2, String str2, long j) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = j;
        this.LJ = str2;
        this.LJFF = z2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1243880iMh(String str, int i, boolean z, boolean z2, String str2, long j, int i2) {
        boolean z3 = z2;
        boolean z4 = z;
        long j2 = j;
        String str3 = str;
        int i3 = (i2 & 1) != 0 ? 0 : i;
        str3 = (i2 & 2) != 0 ? "" : str3;
        z4 = (i2 & 4) != 0 ? false : z4;
        j2 = (i2 & 8) != 0 ? 0L : j2;
        this(str3, i3, z4, (i2 & 32) != 0 ? false : z3, (i2 & 16) == 0 ? str2 : "", j2);
    }
}
