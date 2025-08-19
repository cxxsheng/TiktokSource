package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18VF, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18VF implements C18UI {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IdleBundle:%s", this.LIZ);
    }

    public C18VF(String idleReason) {
        Intrinsics.checkNotNullParameter(idleReason, "idleReason");
        this.LIZ = idleReason;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18VF)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C18VF) obj).LIZ}, new Object[]{this.LIZ});
    }
}
