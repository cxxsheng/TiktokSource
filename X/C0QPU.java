package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QPU, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QPU implements InterfaceC19675511ri {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0QPU) {
            return CheckNpe.checkEqual(((C0QPU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    @Override // X.InterfaceC19675511ri
    public final boolean isGlobal() {
        return false;
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FollowUserIntent:%s,%s,%s,%s", LIZ());
    }

    public C0QPU(boolean z, String followUserId) {
        Intrinsics.checkNotNullParameter(followUserId, "followUserId");
        this.LIZ = z;
        this.LIZIZ = followUserId;
        this.LIZJ = "";
        this.LIZLLL = "";
    }
}
