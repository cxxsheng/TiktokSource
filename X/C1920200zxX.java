package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zxX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920200zxX {
    public final int LIZ;
    public final String LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1920200zxX) {
            return CheckNpe.checkEqual(((C1920200zxX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MDRiskInfo:%s,%s,%s", LIZ());
    }

    public C1920200zxX(int i, String logId, long j) {
        Intrinsics.checkNotNullParameter(logId, "logId");
        this.LIZ = i;
        this.LIZIZ = logId;
        this.LIZJ = j;
    }
}
