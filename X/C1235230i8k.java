package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0i8k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235230i8k {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final C1235240i8l LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1235230i8k) {
            return CheckNpe.checkEqual(((C1235230i8k) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SwitchConfig:%s,%s,%s", LIZ());
    }

    public C1235230i8k() {
        this(false, false, new C1235240i8l(true, true, true));
    }

    public C1235230i8k(boolean z, boolean z2, C1235240i8l c1235240i8l) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = c1235240i8l;
    }
}
