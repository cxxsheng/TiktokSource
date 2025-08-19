package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0sYt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1635840sYt {
    public int LIZ;
    public long LIZIZ;
    public long LIZJ;

    public C1635840sYt() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1635840sYt) {
            return CheckNpe.checkEqual(((C1635840sYt) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GiftSendDetail:%s,%s,%s", LIZ());
    }

    public C1635840sYt(int i) {
        this.LIZ = 0;
        this.LIZIZ = 0L;
        this.LIZJ = 0L;
    }
}
