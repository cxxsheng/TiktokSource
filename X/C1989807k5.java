package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07k5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1989807k5 {
    public final int LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1989807k5) {
            return CheckNpe.checkEqual(((C1989807k5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AssetFrequentStruct:%s,%s", LIZ());
    }

    public C1989807k5(int i, long j) {
        this.LIZ = i;
        this.LIZIZ = j;
    }
}
