package X;

import android.os.SystemClock;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zbJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1906420zbJ {
    public final String LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final long LJ;

    public C1906420zbJ() {
        this(null, 0L, 0L, 31);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1906420zbJ) {
            return CheckNpe.checkEqual(((C1906420zbJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MonitorData:%s,%s,%s,%s,%s", LIZ());
    }

    public C1906420zbJ(String uuid, long j, long j2, int i) {
        uuid = (i & 1) != 0 ? UUID.randomUUID().toString() : uuid;
        j = (i & 2) != 0 ? SystemClock.elapsedRealtime() : j;
        j2 = (i & 4) != 0 ? 0L : j2;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.LIZ = uuid;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = 0L;
        this.LJ = 0L;
    }
}
