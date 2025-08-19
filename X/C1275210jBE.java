package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0jBE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1275210jBE {
    public int LIZ;
    public int LIZIZ;

    public C1275210jBE() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1275210jBE) {
            return CheckNpe.checkEqual(((C1275210jBE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SProbeConfig:%s,%s", LIZ());
    }

    public C1275210jBE(int i) {
        this.LIZ = 0;
        this.LIZIZ = 48;
    }
}
