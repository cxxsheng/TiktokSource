package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0dHA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1048250dHA {
    public final int LIZIZ;
    public final int LIZLLL;
    public final int LIZ = 0;
    public final int LIZJ = 0;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1048250dHA) {
            return CheckNpe.checkEqual(((C1048250dHA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Layout$Margins:%s,%s,%s,%s", LIZ());
    }

    public C1048250dHA(int i, int i2) {
        this.LIZIZ = i;
        this.LIZLLL = i2;
    }
}
