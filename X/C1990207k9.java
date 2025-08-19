package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07k9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1990207k9 {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1990207k9) {
            return CheckNpe.checkEqual(((C1990207k9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RequestParam:%s", LIZ());
    }

    public C1990207k9(boolean z) {
        this.LIZ = z;
    }
}
