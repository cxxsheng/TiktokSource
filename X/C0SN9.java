package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0SN9, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SN9 {
    public final long LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final boolean LJFF;
    public final boolean LJI;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0SN9) {
            return CheckNpe.checkEqual(((C0SN9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SeekInfo:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C0SN9(long j, float f, float f2, boolean z, boolean z2, int i) {
        f = (i & 8) != 0 ? 0.0f : f;
        f2 = (i & 16) != 0 ? 0.0f : f2;
        z = (i & 32) != 0 ? true : z;
        z2 = (i & 64) != 0 ? false : z2;
        this.LIZ = j;
        this.LIZIZ = false;
        this.LIZJ = 0;
        this.LIZLLL = f;
        this.LJ = f2;
        this.LJFF = z;
        this.LJI = z2;
    }
}
