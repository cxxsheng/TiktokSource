package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UOf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C775700UOf {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C775700UOf) {
            return CheckNpe.checkEqual(((C775700UOf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExitGuideButtonOccupyEvent:%s", LIZ());
    }

    public C775700UOf(boolean z) {
        this.LIZ = z;
    }
}
