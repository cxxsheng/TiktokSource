package X;

import com.bytedance.squirtle.security.route.api.RouteLogType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0i9b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235760i9b {
    public final C5745025s LIZ;
    public final RouteLogType LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1235760i9b) {
            return CheckNpe.checkEqual(((C1235760i9b) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RouteLogRawData:%s,%s", LIZ());
    }

    public C1235760i9b(C5745025s c5745025s, RouteLogType routeLogType) {
        this.LIZ = c5745025s;
        this.LIZIZ = routeLogType;
    }
}
