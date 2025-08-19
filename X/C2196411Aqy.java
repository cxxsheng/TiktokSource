package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1Aqy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2196411Aqy {
    public boolean LIZ;
    public int LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public boolean LJFF;

    public C2196411Aqy() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2196411Aqy) {
            return CheckNpe.checkEqual(((C2196411Aqy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DiversionDialogButtonBrightConfig:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C2196411Aqy(int i) {
        this.LIZ = false;
        this.LIZIZ = 2;
        this.LIZJ = 300L;
        this.LIZLLL = 200L;
        this.LJ = 1000L;
        this.LJFF = false;
    }
}
