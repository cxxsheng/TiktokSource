package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14P7, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14P7 {
    public final long LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final long LJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C14P7) {
            return CheckNpe.checkEqual(((C14P7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("JoinChannelParams:%s,%s,%s,%s,%s", LIZ());
    }

    public C14P7(int i, int i2, int i3, long j) {
        long jCurrentTimeMillis;
        i2 = (i3 & 8) != 0 ? 0 : i2;
        if ((i3 & 16) != 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = 0;
        this.LIZLLL = i2;
        this.LJ = jCurrentTimeMillis;
    }
}
