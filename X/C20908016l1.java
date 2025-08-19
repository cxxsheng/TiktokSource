package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16l1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20908016l1 {
    public final long LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final long LJI;
    public boolean LJII;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, Boolean.valueOf(this.LIZLLL), this.LJ, Integer.valueOf(this.LJFF), Long.valueOf(this.LJI), Boolean.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20908016l1) {
            return CheckNpe.checkEqual(((C20908016l1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LeaveParams:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C20908016l1(long j, int i, String reqSrc, boolean z, String isManager, int i2, int i3) {
        long jCurrentTimeMillis;
        z = (i3 & 8) != 0 ? false : z;
        isManager = (i3 & 16) != 0 ? "0" : isManager;
        i2 = (i3 & 32) != 0 ? C20925916nu.LIZ(reqSrc) : i2;
        if ((i3 & 64) != 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        Intrinsics.checkNotNullParameter(isManager, "isManager");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = reqSrc;
        this.LIZLLL = z;
        this.LJ = isManager;
        this.LJFF = i2;
        this.LJI = jCurrentTimeMillis;
        this.LJII = false;
    }
}
