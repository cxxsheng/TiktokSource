package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Rv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2160808Rv {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2160808Rv) {
            return CheckNpe.checkEqual(((C2160808Rv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RouteConfig:%s,%s", LIZ());
    }

    public C2160808Rv(String routeScheme, String enterFrom) {
        Intrinsics.checkNotNullParameter(routeScheme, "routeScheme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = routeScheme;
        this.LIZIZ = enterFrom;
    }
}
