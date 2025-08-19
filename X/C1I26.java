package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I26, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I26 {
    public final List<C1I27> LIZ;
    public final List<List<C1I27>> LIZIZ;
    public final List<AbstractC19860612gT> LIZJ;
    public final List<C1I27> LIZLLL;

    public C1I26() {
        this(null, null, 15);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1I26) {
            return CheckNpe.checkEqual(((C1I26) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PermissionState:%s,%s,%s,%s", LIZ());
    }

    public C1I26(List normalPermissions, List specialPermissions, int i) {
        ArrayList grantedPermissions;
        if ((i & 1) != 0) {
            grantedPermissions = new ArrayList();
        } else {
            grantedPermissions = null;
        }
        normalPermissions = (i & 2) != 0 ? new ArrayList() : normalPermissions;
        specialPermissions = (i & 4) != 0 ? new ArrayList() : specialPermissions;
        ArrayList skipPermissions = (i & 8) != 0 ? new ArrayList() : null;
        Intrinsics.checkNotNullParameter(grantedPermissions, "grantedPermissions");
        Intrinsics.checkNotNullParameter(normalPermissions, "normalPermissions");
        Intrinsics.checkNotNullParameter(specialPermissions, "specialPermissions");
        Intrinsics.checkNotNullParameter(skipPermissions, "skipPermissions");
        this.LIZ = grantedPermissions;
        this.LIZIZ = normalPermissions;
        this.LIZJ = specialPermissions;
        this.LIZLLL = skipPermissions;
    }
}
