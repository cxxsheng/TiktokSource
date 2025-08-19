package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.127J, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C127J extends AbstractC197518129p {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C127J) {
            return CheckNpe.checkEqual(((C127J) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExciteEventData$CloseAdPage:%s", LIZ());
    }

    public C127J(boolean z) {
        this.LIZ = z;
    }
}
