package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Wj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C389001Wj {
    public final C388901Wi LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C389001Wj) {
            return CheckNpe.checkEqual(((C389001Wj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AwemePermissionProtectionStrategyWrapper:%s,%s,%s", LIZ());
    }

    public C389001Wj(C388901Wi strategy, String routes, String permission) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(routes, "routes");
        Intrinsics.checkNotNullParameter(permission, "permission");
        this.LIZ = strategy;
        this.LIZIZ = routes;
        this.LIZJ = permission;
    }
}
