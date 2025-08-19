package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0USk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776790USk {
    public final float LIZ;
    public final float LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776790USk) {
            return CheckNpe.checkEqual(((C776790USk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FlingCalculator$FlingInfo:%s,%s,%s", LIZ());
    }

    public C776790USk(float f, float f2, long j) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = j;
    }
}
