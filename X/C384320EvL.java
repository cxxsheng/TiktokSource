package X;

import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0EvL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384320EvL extends C384390EvS {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;
    public final int LJIILIIL;
    public final int LJIILJJIL;
    public int LJIILL;
    public final int LJIILLIIL;
    public final int LJIIZILJ;
    public int LJIJ;
    public final int LJIJI;
    public final int LJIJJ;
    public int LJIJJLI;
    public final int LJIL;

    public C384320EvL() {
        this(false, NitaOptAB.OPEN_ALL);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C384320EvL) {
            return CheckNpe.checkEqual(((C384320EvL) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveTabSkylightUiState:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C384320EvL(boolean z, int i) {
        this((i & 1) != 0 ? false : z, false, false, false, false, false, false);
    }

    public C384320EvL(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
        this.LJI = z7;
        this.LJII = 17;
        this.LJIIIIZZ = 88;
        this.LJIIIZ = 5;
        this.LJIIJ = 3;
        this.LJIIJJI = 88;
        this.LJIIL = 5;
        this.LJIILIIL = 3;
        this.LJIILJJIL = 60;
        this.LJIILL = 12;
        this.LJIILLIIL = 16;
        this.LJIIZILJ = CameraPositionSearchWaitTime.DEFAULT;
        this.LJIJ = 12;
        this.LJIJI = 16;
        this.LJIJJ = 51;
        this.LJIL = 8;
    }
}
