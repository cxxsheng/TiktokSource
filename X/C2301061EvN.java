package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1EvN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301061EvN {
    public int LIZ = 3;
    public int LIZIZ = 0;
    public int LIZJ = 10;
    public int LIZLLL = 3;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2301061EvN) {
            return CheckNpe.checkEqual(((C2301061EvN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MemoryMonitorManager$Config:%s,%s,%s,%s", LIZ());
    }
}
