package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.06x4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1815506x4 extends AbstractC1128204Mr {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1815506x4) {
            return CheckNpe.checkEqual(((C1815506x4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MoveButtonCommand:%s", LIZ());
    }

    public C1815506x4(boolean z) {
        this.LIZ = z;
    }
}
