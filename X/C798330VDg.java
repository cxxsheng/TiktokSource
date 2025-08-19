package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0VDg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C798330VDg {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public int LIZLLL;

    public C798330VDg() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C798330VDg) {
            return CheckNpe.checkEqual(((C798330VDg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CarrierOneKeyDuration:%s,%s,%s,%s", LIZ());
    }

    public C798330VDg(int i) {
        this.LIZ = 0L;
        this.LIZIZ = 0L;
        this.LIZJ = 0L;
        this.LIZLLL = -1;
    }
}
