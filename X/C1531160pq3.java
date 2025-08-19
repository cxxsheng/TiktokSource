package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0pq3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1531160pq3 {
    public final int LIZ;
    public final String LIZIZ;
    public int LIZJ;
    public String LIZLLL;

    public C1531160pq3() {
        this(0, null, 15);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1531160pq3) {
            return CheckNpe.checkEqual(((C1531160pq3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IESGurdResError:%s,%s,%s,%s", LIZ());
    }

    public C1531160pq3(int i, String str, int i2) {
        i = (i2 & 1) != 0 ? 0 : i;
        str = (i2 & 2) != 0 ? null : str;
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = 0;
        this.LIZLLL = null;
    }
}
