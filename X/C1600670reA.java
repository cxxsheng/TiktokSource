package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0reA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1600670reA {
    public final boolean LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final float LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final float LJI;
    public final float LJII;
    public final float LJIIIIZZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Float.valueOf(this.LJI), Float.valueOf(this.LJII), Float.valueOf(this.LJIIIIZZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1600670reA) {
            return CheckNpe.checkEqual(((C1600670reA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SimpleDanmakuConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1600670reA(boolean z, int i, int i2, float f, int i3, int i4, float f2, float f3, float f4) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = f;
        this.LJ = i3;
        this.LJFF = i4;
        this.LJI = f2;
        this.LJII = f3;
        this.LJIIIIZZ = f4;
    }
}
