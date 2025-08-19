package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0EdT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373240EdT {
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final boolean LIZLLL;
    public final float LJ;
    public final long LJFF;
    public final long LJI;
    public final boolean LJII;
    public final int LJIIIIZZ;
    public final long LJIIIZ;
    public final List<C371590Eao> LJIIJ;
    public final long LJIIJJI;
    public C373260EdV LJIIL;

    public C373240EdT() {
        throw null;
    }

    public final void LIZ() {
        C373260EdV c373260EdV = this.LJIIL;
        c373260EdV.LIZIZ = true;
        c373260EdV.LIZ = true;
    }

    public final boolean LIZIZ() {
        C373260EdV c373260EdV = this.LJIIL;
        if (!c373260EdV.LIZIZ && !c373260EdV.LIZ) {
            return false;
        }
        return true;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("PointerInputChange(id=");
        sb.append((Object) C371100Ea1.LIZIZ(this.LIZ));
        sb.append(", uptimeMillis=");
        sb.append(this.LIZIZ);
        sb.append(", position=");
        sb.append((Object) C0EYM.LJIIIZ(this.LIZJ));
        sb.append(", pressed=");
        sb.append(this.LIZLLL);
        sb.append(", pressure=");
        sb.append(this.LJ);
        sb.append(", previousUptimeMillis=");
        sb.append(this.LJFF);
        sb.append(", previousPosition=");
        sb.append((Object) C0EYM.LJIIIZ(this.LJI));
        sb.append(", previousPressed=");
        sb.append(this.LJII);
        sb.append(", isConsumed=");
        sb.append(LIZIZ());
        sb.append(", type=");
        int i = this.LJIIIIZZ;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        str = "Unknown";
                    } else {
                        str = "Eraser";
                    }
                } else {
                    str = "Stylus";
                }
            } else {
                str = "Mouse";
            }
        } else {
            str = "Touch";
        }
        sb.append((Object) str);
        sb.append(", historical=");
        List<C371590Eao> listEmptyList = this.LJIIJ;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        sb.append(listEmptyList);
        sb.append(",scrollDelta=");
        sb.append((Object) C0EYM.LJIIIZ(this.LJIIIZ));
        sb.append(')');
        return sb.toString();
    }

    public C373240EdT(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, boolean z3, int i, long j6) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = z;
        this.LJ = f;
        this.LJFF = j4;
        this.LJI = j5;
        this.LJII = z2;
        this.LJIIIIZZ = i;
        this.LJIIIZ = j6;
        this.LJIIJJI = C0EYM.LIZIZ;
        this.LJIIL = new C373260EdV(z3, z3);
    }

    public C373240EdT(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, int i, List list, long j6, long j7) {
        this(j, j2, j3, z, f, j4, j5, z2, false, i, j6);
        this.LJIIJ = list;
        this.LJIIJJI = j7;
    }
}
