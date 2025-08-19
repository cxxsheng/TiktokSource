package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0VCf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C798060VCf {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public int LIZLLL;

    public C798060VCf() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C798060VCf) {
            return CheckNpe.checkEqual(((C798060VCf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChainOneKeyDuration:%s,%s,%s,%s", LIZ());
    }

    public C798060VCf(int i) {
        this.LIZ = 0L;
        this.LIZIZ = 0L;
        this.LIZJ = 0L;
        this.LIZLLL = 1;
    }
}
