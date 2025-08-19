package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.03qA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1008303qA {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1008303qA) {
            return CheckNpe.checkEqual(((C1008303qA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RSItemStyleConfig:%s", LIZ());
    }

    public C1008303qA() {
        this(0);
    }

    public C1008303qA(int i) {
        this.LIZ = i;
    }
}
