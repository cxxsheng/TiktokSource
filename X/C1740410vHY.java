package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vHY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740410vHY {
    public final AbstractC1741440vJD LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UpdateCase:%s", this.LIZ);
    }

    public C1740410vHY(AbstractC1741440vJD reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZ = reason;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1740410vHY)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1740410vHY) obj).LIZ}, new Object[]{this.LIZ});
    }
}
