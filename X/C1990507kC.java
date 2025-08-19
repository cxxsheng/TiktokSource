package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07kC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1990507kC {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1990507kC) {
            return CheckNpe.checkEqual(((C1990507kC) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BottomSheetRouteConfigure:%s", LIZ());
    }

    public C1990507kC() {
        this(false);
    }

    public C1990507kC(boolean z) {
        this.LIZ = z;
    }
}
