package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Tvg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C766730Tvg {
    public final long LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C766730Tvg) {
            return CheckNpe.checkEqual(((C766730Tvg) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SelectFramePreviewStates:%s,%s,%s", LIZIZ());
    }

    public C766730Tvg(long j, long j2, boolean z) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = z;
    }

    public static C766730Tvg LIZ(C766730Tvg c766730Tvg, long j, long j2, boolean z, int i) {
        boolean z2 = z;
        long j3 = j2;
        long j4 = j;
        if ((i & 1) != 0) {
            j4 = c766730Tvg.LIZ;
        }
        if ((i & 2) != 0) {
            j3 = c766730Tvg.LIZIZ;
        }
        if ((i & 4) != 0) {
            z2 = c766730Tvg.LIZJ;
        }
        c766730Tvg.getClass();
        return new C766730Tvg(j4, j3, z2);
    }
}
