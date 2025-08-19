package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sLb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1627600sLb extends AbstractC1627620sLd {
    public final AbstractC1627460sLN LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Plan$Notify:%s", this.LIZ);
    }

    public C1627600sLb(C1627470sLO event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ = event;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1627600sLb)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1627600sLb) obj).LIZ}, new Object[]{this.LIZ});
    }
}
