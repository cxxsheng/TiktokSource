package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hh7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1218100hh7 {
    public final C1218110hh8 LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1218100hh7) {
            return CheckNpe.checkEqual(((C1218100hh7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OpenLynxDialogEvent:%s,%s", LIZ());
    }

    public C1218100hh7(C1218110hh8 openLynxParams, int i) {
        Intrinsics.checkNotNullParameter(openLynxParams, "openLynxParams");
        this.LIZ = openLynxParams;
        this.LIZIZ = i;
    }
}
