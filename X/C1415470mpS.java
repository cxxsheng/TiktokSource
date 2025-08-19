package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mpS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1415470mpS {
    public final Map<String, Object> LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), this.LIZJ, Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1415470mpS) {
            return CheckNpe.checkEqual(((C1415470mpS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveFansContactData:%s,%s,%s,%s", LIZ());
    }

    public C1415470mpS(long j, long j2, String secUid, Map extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        this.LIZ = extra;
        this.LIZIZ = j;
        this.LIZJ = secUid;
        this.LIZLLL = j2;
    }
}
