package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UOT, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UOT {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UOT) {
            return CheckNpe.checkEqual(((C0UOT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SkyLightShownEvent:%s", LIZ());
    }

    public C0UOT(boolean z) {
        this.LIZ = z;
    }
}
