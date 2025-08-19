package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.139U, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C139U {
    public final float LIZ;
    public final float LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;
    public final float LJ;
    public final float LJFF;
    public final int LJI;
    public final float LJII;
    public final float LJIIIIZZ;
    public final int LJIIIZ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Float.valueOf(this.LJFF), Integer.valueOf(this.LJI), Float.valueOf(this.LJII), Float.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C139U) {
            return CheckNpe.checkEqual(((C139U) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OHRServiceInput:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C139U(float f, float f2, long j, int i, float f3, float f4, int i2, float f5, float f6, int i3) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = j;
        this.LIZLLL = i;
        this.LJ = f3;
        this.LJFF = f4;
        this.LJI = i2;
        this.LJII = f5;
        this.LJIIIIZZ = f6;
        this.LJIIIZ = i3;
    }
}
