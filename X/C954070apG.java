package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0apG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C954070apG {
    public final boolean LIZ;
    public final boolean LIZIZ = false;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C954070apG) {
            return CheckNpe.checkEqual(((C954070apG) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProfileStandardHonourWallComponent$SpreadInfo:%s,%s", LIZ());
    }

    public C954070apG(boolean z) {
        this.LIZ = z;
    }
}
