package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0QlW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683990QlW {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C683990QlW) {
            return CheckNpe.checkEqual(((C683990QlW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BalanceData:%s,%s", LIZ());
    }

    public C683990QlW(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
