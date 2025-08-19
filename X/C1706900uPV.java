package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uPV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1706900uPV {
    public String LIZ;
    public long LIZIZ;
    public int LIZJ;
    public long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1706900uPV) {
            return CheckNpe.checkEqual(((C1706900uPV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReadLiveData$SimpleMessage:%s,%s,%s,%s", LIZ());
    }

    public C1706900uPV(int i, long j, long j2, String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.LIZ = uuid;
        this.LIZIZ = j;
        this.LIZJ = i;
        this.LIZLLL = j2;
    }
}
