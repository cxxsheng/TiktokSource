package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Sst, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C739520Sst {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final int LJ;

    public C739520Sst() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 31);
    }

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C739520Sst) {
            return CheckNpe.checkEqual(((C739520Sst) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PositionInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public C739520Sst(float f, float f2, float f3, float f4, int i) {
        f = (i & 1) != 0 ? 0.5f : f;
        f2 = (i & 2) != 0 ? 0.5f : f2;
        f3 = (i & 4) != 0 ? 1.0f : f3;
        f4 = (i & 8) != 0 ? 0.0f : f4;
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = 0;
    }
}
