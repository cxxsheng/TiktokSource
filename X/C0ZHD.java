package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ZHD, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZHD {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public C0ZHD() {
        this(false, 15);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0ZHD) {
            return CheckNpe.checkEqual(((C0ZHD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AiCopilotModuleConfig:%s,%s,%s,%s", LIZ());
    }

    public C0ZHD(boolean z, int i) {
        boolean z2;
        boolean z3;
        if ((i & 1) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i & 2) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean z4 = (i & 4) != 0;
        z = (i & 8) != 0 ? false : z;
        this.LIZ = z2;
        this.LIZIZ = z3;
        this.LIZJ = z4;
        this.LIZLLL = z;
    }
}
