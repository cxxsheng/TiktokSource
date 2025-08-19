package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UZ1, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UZ1 {
    public final C778490UYy LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FlsUserLeaveRoomParam:%s", this.LIZ);
    }

    public C0UZ1(C778490UYy whoLeave) {
        Intrinsics.checkNotNullParameter(whoLeave, "whoLeave");
        this.LIZ = whoLeave;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UZ1)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0UZ1) obj).LIZ}, new Object[]{this.LIZ});
    }
}
