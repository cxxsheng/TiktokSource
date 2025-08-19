package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0USV, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0USV {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0USV) {
            return CheckNpe.checkEqual(((C0USV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HomeSideBarStateChangedEvent:%s", LIZ());
    }

    public C0USV(boolean z) {
        this.LIZ = z;
    }
}
