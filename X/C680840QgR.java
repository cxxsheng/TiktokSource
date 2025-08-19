package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0QgR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C680840QgR {
    public final int LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C680840QgR) {
            return CheckNpe.checkEqual(((C680840QgR) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIGCTopBarSceneStates:%s,%s,%s,%s", LIZIZ());
    }

    public C680840QgR(int i, int i2, boolean z, boolean z2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }

    public static C680840QgR LIZ(C680840QgR c680840QgR, int i, boolean z, boolean z2, int i2) {
        int i3;
        if ((i2 & 1) != 0) {
            i = c680840QgR.LIZ;
        }
        if ((i2 & 2) != 0) {
            i3 = c680840QgR.LIZIZ;
        } else {
            i3 = 0;
        }
        if ((i2 & 4) != 0) {
            z = c680840QgR.LIZJ;
        }
        if ((i2 & 8) != 0) {
            z2 = c680840QgR.LIZLLL;
        }
        c680840QgR.getClass();
        return new C680840QgR(i, i3, z, z2);
    }
}
