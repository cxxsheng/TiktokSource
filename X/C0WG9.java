package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0WG9, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WG9 {
    public final int LIZ;
    public final boolean LIZIZ = false;
    public final int LIZJ = 0;
    public String LIZLLL;
    public String LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0WG9) {
            return CheckNpe.checkEqual(((C0WG9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MomentFetchParams:%s,%s,%s", LIZ());
    }

    public C0WG9(int i) {
        this.LIZ = i;
    }
}
