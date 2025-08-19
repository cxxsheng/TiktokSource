package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0sLf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1627640sLf extends AbstractC1627620sLd {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1627640sLf) {
            return CheckNpe.checkEqual(((C1627640sLf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Plan$Scroll:%s", LIZ());
    }

    public C1627640sLf(int i) {
        this.LIZ = i;
    }
}
