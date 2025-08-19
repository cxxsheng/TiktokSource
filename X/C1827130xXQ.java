package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xXQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1827130xXQ {
    public final boolean LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final long LJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1827130xXQ) {
            return CheckNpe.checkEqual(((C1827130xXQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IXrtcProxyService$FeedShareLiveParams:%s,%s,%s,%s,%s", LIZ());
    }

    public C1827130xXQ(boolean z, String roomId, boolean z2, boolean z3, long j) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.LIZ = z;
        this.LIZIZ = roomId;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = j;
    }
}
