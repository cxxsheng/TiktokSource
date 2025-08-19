package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0i34, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1231710i34 {
    public int LIZ;
    public long LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public final long LJIIJ;
    public long LJIIJJI;
    public int LJIIL;

    public C1231710i34() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Long.valueOf(this.LJFF), Long.valueOf(this.LJI), Long.valueOf(this.LJII), Long.valueOf(this.LJIIIIZZ), Long.valueOf(this.LJIIIZ), Long.valueOf(this.LJIIJ), Long.valueOf(this.LJIIJJI), Integer.valueOf(this.LJIIL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1231710i34) {
            return CheckNpe.checkEqual(((C1231710i34) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MiddlePageMonitorComponent$MonitoringData:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1231710i34(int i) {
        this.LIZ = 0;
        this.LIZIZ = 0L;
        this.LIZJ = true;
        this.LIZLLL = -1L;
        this.LJ = -1L;
        this.LJFF = -1L;
        this.LJI = -1L;
        this.LJII = -1L;
        this.LJIIIIZZ = -1L;
        this.LJIIIZ = -1L;
        this.LJIIJ = -1L;
        this.LJIIJJI = -1L;
        this.LJIIL = -1;
    }
}
