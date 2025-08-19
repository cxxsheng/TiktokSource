package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UR2, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UR2 {
    public final String LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UR2) {
            return CheckNpe.checkEqual(((C0UR2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BadgerReport:%s,%s,%s,%s", LIZ());
    }

    public C0UR2(String str, int i, boolean z, long j) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = j;
    }
}
