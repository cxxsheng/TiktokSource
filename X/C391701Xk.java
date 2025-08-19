package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Xk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C391701Xk {
    public final long LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C391701Xk) {
            return CheckNpe.checkEqual(((C391701Xk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BuffLevelInfo:%s,%s", LIZ());
    }

    public C391701Xk(long j, int i) {
        this.LIZ = j;
        this.LIZIZ = i;
    }
}
