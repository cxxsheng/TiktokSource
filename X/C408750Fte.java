package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Fte, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408750Fte {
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
        if (obj instanceof C408750Fte) {
            return CheckNpe.checkEqual(((C408750Fte) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Scale:%s,%s,%s", LIZ());
    }

    public C408750Fte(float f, float f2, long j) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = j;
    }
}
