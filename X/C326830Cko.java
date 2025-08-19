package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Cko, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326830Cko {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C326830Cko) {
            return CheckNpe.checkEqual(((C326830Cko) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScrollInfo:%s,%s", LIZ());
    }

    public C326830Cko(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
