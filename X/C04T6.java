package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.04T6, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04T6 extends AbstractC1128204Mr {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C04T6) {
            return CheckNpe.checkEqual(((C04T6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LandscapeVisibilityCommand:%s", LIZ());
    }

    public C04T6(int i) {
        this.LIZ = i;
    }
}
