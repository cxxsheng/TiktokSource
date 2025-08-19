package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0T5t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745420T5t {
    public boolean LIZ;
    public int LIZIZ;
    public String LIZJ;
    public long LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public String LJI;
    public long LJII;

    public C745420T5t() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, Long.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), this.LJI, Long.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C745420T5t) {
            return CheckNpe.checkEqual(((C745420T5t) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SaveLocalTracker:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C745420T5t(int i) {
        this.LIZ = false;
        this.LIZIZ = 0;
        this.LIZJ = "";
        this.LIZLLL = -1L;
        this.LJ = false;
        this.LJFF = true;
        this.LJI = "";
        this.LJII = 0L;
    }
}
