package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.06FD, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06FD {
    public final boolean LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF = false;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C06FD) {
            return CheckNpe.checkEqual(((C06FD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LandscapeInteractionModel$LandscapeInteractionInfo:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C06FD(boolean z, boolean z2, float f, float f2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = z2;
        this.LJ = z3;
    }
}
