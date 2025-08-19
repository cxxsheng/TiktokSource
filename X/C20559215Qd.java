package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.15Qd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20559215Qd implements InterfaceC20556715Pe {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20559215Qd) {
            return CheckNpe.checkEqual(((C20559215Qd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FloatWindowState:%s,%s", LIZ());
    }

    public C20559215Qd() {
        this(false, false);
    }

    public C20559215Qd(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
