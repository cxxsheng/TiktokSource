package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hh8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1218110hh8 {
    public final String LIZ;
    public final double LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Double.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1218110hh8) {
            return CheckNpe.checkEqual(((C1218110hh8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OpenLynxDialogParams:%s,%s", LIZ());
    }

    public C1218110hh8(String scheme, double d) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        this.LIZ = scheme;
        this.LIZIZ = d;
    }
}
