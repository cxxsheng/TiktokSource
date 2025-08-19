package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.04OH, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04OH extends AbstractC1128204Mr {
    public final Object[] LIZ() {
        return new Object[]{0, null, null};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C04OH) {
            return CheckNpe.checkEqual(((C04OH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AudienceGameVisibilityCommand:%s,%s,%s", LIZ());
    }
}
