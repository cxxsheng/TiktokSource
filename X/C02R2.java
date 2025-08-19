package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02R2, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02R2 {
    public final boolean LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C02R2) {
            return CheckNpe.checkEqual(((C02R2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommonExpireAutoCleanV2$PathSegment:%s,%s", LIZ());
    }

    public C02R2(boolean z, String pathSegment) {
        Intrinsics.checkNotNullParameter(pathSegment, "pathSegment");
        this.LIZ = z;
        this.LIZIZ = pathSegment;
    }
}
