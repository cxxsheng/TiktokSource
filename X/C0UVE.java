package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UVE, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UVE {
    public final long LIZ;
    public final int LIZIZ;
    public final float LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UVE) {
            return CheckNpe.checkEqual(((C0UVE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayTimeLine:%s,%s,%s", LIZ());
    }

    public C0UVE(float f, int i, long j) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = f;
    }
}
