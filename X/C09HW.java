package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09HW, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09HW {
    public final String LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C09HW) {
            return CheckNpe.checkEqual(((C09HW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TheaterStatusBarColorGradient:%s,%s", LIZ());
    }

    public C09HW(String uniqueId, boolean z) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        this.LIZ = uniqueId;
        this.LIZIZ = z;
    }
}
