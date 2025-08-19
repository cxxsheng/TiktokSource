package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07ow, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2019907ow {
    public final long LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2019907ow) {
            return CheckNpe.checkEqual(((C2019907ow) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FrequencyBarrier:%s,%s", LIZ());
    }

    public C2019907ow(long j, int i) {
        this.LIZ = j;
        this.LIZIZ = i;
    }
}
