package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cC2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1006630cC2 {
    public final boolean LIZ;
    public final long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public int LJ;
    public long LJFF;
    public boolean LJI;
    public boolean LJII;
    public final String LJIIIIZZ;
    public long LJIIIZ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Long.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII), this.LJIIIIZZ, Long.valueOf(this.LJIIIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1006630cC2) {
            return CheckNpe.checkEqual(((C1006630cC2) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyPageLoadTimer$NearbyTimeRecordModel:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final long LIZIZ() {
        long j = this.LJIIIZ;
        long j2 = this.LJFF;
        if (0 <= j2 && j2 <= j) {
            return j - j2;
        }
        return -1L;
    }

    public final long LIZJ() {
        if (this.LIZ && this.LJII) {
            return -1L;
        }
        long j = this.LJFF;
        long j2 = this.LIZLLL;
        if (0 > j2 || j2 > j) {
            return -1L;
        }
        return j - j2;
    }

    public final long LIZ() {
        long j;
        long j2;
        if (this.LIZ) {
            if (this.LJII) {
                j = this.LJIIIZ;
                j2 = this.LIZIZ;
            } else if (this.LJI && this.LJ > 0) {
                j = this.LJIIIZ;
                j2 = this.LIZIZ;
            } else {
                j = this.LJFF;
                j2 = this.LIZIZ;
            }
            return j - j2;
        }
        return -1L;
    }

    public C1006630cC2(boolean z, long j, String display, int i) {
        j = (i & 2) != 0 ? 0L : j;
        display = (i & 256) != 0 ? "dual" : display;
        Intrinsics.checkNotNullParameter(display, "display");
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = 0L;
        this.LIZLLL = 0L;
        this.LJ = 0;
        this.LJFF = 0L;
        this.LJI = false;
        this.LJII = false;
        this.LJIIIIZZ = display;
        this.LJIIIZ = 0L;
    }
}
