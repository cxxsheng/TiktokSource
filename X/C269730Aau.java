package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Aau, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269730Aau {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public C269730Aau() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C269730Aau) {
            return CheckNpe.checkEqual(((C269730Aau) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("KSongSettingKey:%s,%s,%s,%s,%s", LIZIZ());
    }

    public /* synthetic */ C269730Aau(int i) {
        this(false, false, false, false, false);
    }

    public C269730Aau(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
    }

    public static C269730Aau LIZ(C269730Aau c269730Aau, boolean z, boolean z2, boolean z3, boolean z4, int i) {
        boolean z5;
        boolean z6 = z4;
        boolean z7 = z3;
        boolean z8 = z2;
        boolean z9 = z;
        if ((i & 1) != 0) {
            z9 = c269730Aau.LIZ;
        }
        if ((i & 2) != 0) {
            z8 = c269730Aau.LIZIZ;
        }
        if ((i & 4) != 0) {
            z5 = c269730Aau.LIZJ;
        } else {
            z5 = false;
        }
        if ((i & 8) != 0) {
            z7 = c269730Aau.LIZLLL;
        }
        if ((i & 16) != 0) {
            z6 = c269730Aau.LJ;
        }
        c269730Aau.getClass();
        return new C269730Aau(z9, z8, z5, z7, z6);
    }
}
