package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rxi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1612790rxi {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1612790rxi) {
            return CheckNpe.checkEqual(((C1612790rxi) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DiggHolder$DiggCount:%s,%s", LIZ());
    }

    public C1612790rxi(String num, String unit) {
        Intrinsics.checkNotNullParameter(num, "num");
        Intrinsics.checkNotNullParameter(unit, "unit");
        this.LIZ = num;
        this.LIZIZ = unit;
    }
}
