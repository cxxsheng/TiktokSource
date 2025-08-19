package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0DfR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348980DfR {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C348980DfR) {
            return CheckNpe.checkEqual(((C348980DfR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SwitchModeOptimizeVO:%s,%s", LIZ());
    }

    public C348980DfR() {
        this(false, false);
    }

    public C348980DfR(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
