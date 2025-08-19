package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1CYO, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1CYO {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1CYO) {
            return CheckNpe.checkEqual(((C1CYO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EffectUtils$UnzipResult:%s,%s", LIZ());
    }

    public C1CYO(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
