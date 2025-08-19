package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.05Ji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1374305Ji {
    public boolean LIZ;
    public long LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public long LJ;
    public int LJFF;

    public C1374305Ji() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1374305Ji) {
            return CheckNpe.checkEqual(((C1374305Ji) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LandscapeSegmentInfo:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1374305Ji(int i) {
        this.LIZ = false;
        this.LIZIZ = 0L;
        this.LIZJ = 0;
        this.LIZLLL = 0;
        this.LJ = 0L;
        this.LJFF = 0;
    }
}
