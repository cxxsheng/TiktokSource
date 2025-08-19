package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0USP, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0USP {
    public final long LIZIZ;
    public final String LIZ = "GroupCardStateManager";
    public final long LIZJ = 7000;
    public final int LIZLLL = 50;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0USP) {
            return CheckNpe.checkEqual(((C0USP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NetRequestConfig:%s,%s,%s,%s", LIZ());
    }

    public C0USP(long j) {
        this.LIZIZ = j;
    }
}
