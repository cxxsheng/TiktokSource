package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.060O, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C060O {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C060O) {
            return CheckNpe.checkEqual(((C060O) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HideTitleLayoutEvent:%s", LIZ());
    }

    public C060O(boolean z) {
        this.LIZ = z;
    }
}
