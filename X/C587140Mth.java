package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mth, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C587140Mth {
    public final long LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C587140Mth) {
            return CheckNpe.checkEqual(((C587140Mth) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECMallFavoriteSectionHelper$Companion$FilterMonitorInfo:%s,%s,%s", LIZ());
    }

    public C587140Mth(long j, int i, String logId1) {
        Intrinsics.checkNotNullParameter(logId1, "logId1");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = logId1;
    }
}
