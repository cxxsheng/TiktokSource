package X;

import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ljO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1373270ljO {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final int LJFF;
    public final int LJI;
    public final ToolsSeekBarState.Action LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final int LJIIJ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), this.LJII, Boolean.valueOf(this.LJIIIIZZ), Boolean.valueOf(this.LJIIIZ), Integer.valueOf(this.LJIIJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1373270ljO) {
            return CheckNpe.checkEqual(((C1373270ljO) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniPlayControlStates:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public /* synthetic */ C1373270ljO(boolean z, boolean z2, ToolsSeekBarState.Action action) {
        this(true, false, z, false, z2, 0, 0, action, false, true, C719500S4b.LIZ(55));
    }

    public C1373270ljO(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, int i2, ToolsSeekBarState.Action progressAction, boolean z6, boolean z7, int i3) {
        Intrinsics.checkNotNullParameter(progressAction, "progressAction");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = i;
        this.LJI = i2;
        this.LJII = progressAction;
        this.LJIIIIZZ = z6;
        this.LJIIIZ = z7;
        this.LJIIJ = i3;
    }

    public static C1373270ljO LIZ(C1373270ljO c1373270ljO, boolean z, boolean z2, boolean z3, boolean z4, int i, int i2, ToolsSeekBarState.Action action, boolean z5, int i3, int i4) {
        boolean z6;
        boolean z7 = z5;
        ToolsSeekBarState.Action progressAction = action;
        int i5 = i2;
        int i6 = i;
        boolean z8 = z4;
        boolean z9 = z3;
        int i7 = i3;
        boolean z10 = z2;
        boolean z11 = z;
        boolean z12 = false;
        if ((i4 & 1) != 0) {
            z6 = c1373270ljO.LIZ;
        } else {
            z6 = false;
        }
        if ((i4 & 2) != 0) {
            z11 = c1373270ljO.LIZIZ;
        }
        if ((i4 & 4) != 0) {
            z10 = c1373270ljO.LIZJ;
        }
        if ((i4 & 8) != 0) {
            z9 = c1373270ljO.LIZLLL;
        }
        if ((i4 & 16) != 0) {
            z8 = c1373270ljO.LJ;
        }
        if ((i4 & 32) != 0) {
            i6 = c1373270ljO.LJFF;
        }
        if ((i4 & 64) != 0) {
            i5 = c1373270ljO.LJI;
        }
        if ((i4 & 128) != 0) {
            progressAction = c1373270ljO.LJII;
        }
        if ((i4 & 256) != 0) {
            z7 = c1373270ljO.LJIIIIZZ;
        }
        if ((i4 & 512) != 0) {
            z12 = c1373270ljO.LJIIIZ;
        }
        if ((i4 & 1024) != 0) {
            i7 = c1373270ljO.LJIIJ;
        }
        c1373270ljO.getClass();
        Intrinsics.checkNotNullParameter(progressAction, "progressAction");
        return new C1373270ljO(z6, z11, z10, z9, z8, i6, i5, progressAction, z7, z12, i7);
    }
}
