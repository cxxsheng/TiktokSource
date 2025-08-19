package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1EwL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301661EwL {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public float LIZLLL;
    public float LJ;

    public C2301661EwL() {
        this(0.0f, 0.0f, 0.0f, 31);
    }

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2301661EwL) {
            return CheckNpe.checkEqual(((C2301661EwL) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnimState$LiveAnimVary:%s,%s,%s,%s,%s", LIZ());
    }

    public C2301661EwL(float f, float f2, float f3, int i) {
        f = (i & 1) != 0 ? 0.0f : f;
        f2 = (i & 2) != 0 ? 0.0f : f2;
        f3 = (i & 4) != 0 ? 0.0f : f3;
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = 0.0f;
        this.LJ = 0.0f;
    }
}
