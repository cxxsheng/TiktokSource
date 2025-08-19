package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0HMO, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HMO {
    public boolean LIZ;
    public long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0HMO) {
            return CheckNpe.checkEqual(((C0HMO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Config:%s,%s", LIZ());
    }

    public C0HMO(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
