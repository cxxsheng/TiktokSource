package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11zD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19722011zD {
    public final long LIZ;
    public final String LIZIZ;
    public long LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, Long.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19722011zD) {
            return CheckNpe.checkEqual(((C19722011zD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FMPMonitorTracker$DurationRecord:%s,%s,%s,%s", LIZ());
    }

    public C19722011zD(String durationKey, boolean z, long j) {
        Intrinsics.checkNotNullParameter(durationKey, "durationKey");
        this.LIZ = j;
        this.LIZIZ = durationKey;
        this.LIZJ = -1L;
        this.LIZLLL = z;
    }
}
