package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EdU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373250EdU {
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final boolean LJ;
    public final float LJFF;
    public final int LJI;
    public final boolean LJII;
    public final List<C371590Eao> LJIIIIZZ;
    public final long LJIIIZ;
    public final long LJIIJ;

    public C373250EdU() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C373250EdU)) {
            return false;
        }
        C373250EdU c373250EdU = (C373250EdU) obj;
        return C371100Ea1.LIZ(this.LIZ, c373250EdU.LIZ) && this.LIZIZ == c373250EdU.LIZIZ && C0EYM.LIZIZ(this.LIZJ, c373250EdU.LIZJ) && C0EYM.LIZIZ(this.LIZLLL, c373250EdU.LIZLLL) && this.LJ == c373250EdU.LJ && Float.compare(this.LJFF, c373250EdU.LJFF) == 0 && this.LJI == c373250EdU.LJI && this.LJII == c373250EdU.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c373250EdU.LJIIIIZZ) && C0EYM.LIZIZ(this.LJIIIZ, c373250EdU.LJIIIZ) && C0EYM.LIZIZ(this.LJIIJ, c373250EdU.LJIIJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        return ((((((((((((((((((i + ((int) ((j2 >>> 32) ^ j2))) * 31) + C0EYM.LJFF(this.LIZJ)) * 31) + C0EYM.LJFF(this.LIZLLL)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.LJFF)) * 31) + this.LJI) * 31) + (this.LJII ? 1231 : 1237)) * 31) + this.LJIIIIZZ.hashCode()) * 31) + C0EYM.LJFF(this.LJIIIZ)) * 31) + C0EYM.LJFF(this.LJIIJ);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PointerInputEventData(id=");
        sb.append((Object) C371100Ea1.LIZIZ(this.LIZ));
        sb.append(", uptime=");
        sb.append(this.LIZIZ);
        sb.append(", positionOnScreen=");
        sb.append((Object) C0EYM.LJIIIZ(this.LIZJ));
        sb.append(", position=");
        sb.append((Object) C0EYM.LJIIIZ(this.LIZLLL));
        sb.append(", down=");
        sb.append(this.LJ);
        sb.append(", pressure=");
        sb.append(this.LJFF);
        sb.append(", type=");
        int i = this.LJI;
        sb.append((Object) (i != 1 ? i != 2 ? i != 3 ? i != 4 ? "Unknown" : "Eraser" : "Stylus" : "Mouse" : "Touch"));
        sb.append(", issuesEnterExit=");
        sb.append(this.LJII);
        sb.append(", historical=");
        sb.append(this.LJIIIIZZ);
        sb.append(", scrollDelta=");
        sb.append((Object) C0EYM.LJIIIZ(this.LJIIIZ));
        sb.append(", originalEventPosition=");
        sb.append((Object) C0EYM.LJIIIZ(this.LJIIJ));
        sb.append(')');
        return sb.toString();
    }

    public C373250EdU(long j, long j2, long j3, long j4, boolean z, float f, int i, boolean z2, List list, long j5, long j6) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = j4;
        this.LJ = z;
        this.LJFF = f;
        this.LJI = i;
        this.LJII = z2;
        this.LJIIIIZZ = list;
        this.LJIIIZ = j5;
        this.LJIIJ = j6;
    }
}
