package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IR8, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IR8 {
    public final List<String> LIZ;
    public final List<String> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0IR8) {
            return CheckNpe.checkEqual(((C0IR8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LocationSearchInfo:%s,%s", LIZ());
    }

    public C0IR8(List<String> countryNames, List<String> cityNames) {
        Intrinsics.checkNotNullParameter(countryNames, "countryNames");
        Intrinsics.checkNotNullParameter(cityNames, "cityNames");
        this.LIZ = countryNames;
        this.LIZIZ = cityNames;
    }
}
