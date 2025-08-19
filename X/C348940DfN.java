package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0DfN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348940DfN {
    public final boolean LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C348940DfN) {
            return CheckNpe.checkEqual(((C348940DfN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SkuBigPicModeData:%s,%s", LIZ());
    }

    public C348940DfN(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
