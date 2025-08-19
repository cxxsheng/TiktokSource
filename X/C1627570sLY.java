package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sLY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1627570sLY extends AbstractC1627620sLd {
    public final Iterable<AbstractC1627620sLd> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Plan$Parallel:%s", this.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1627570sLY(Iterable<? extends AbstractC1627620sLd> plans) {
        Intrinsics.checkNotNullParameter(plans, "plans");
        this.LIZ = plans;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1627570sLY)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1627570sLY) obj).LIZ}, new Object[]{this.LIZ});
    }
}
