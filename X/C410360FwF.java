package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FwF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C410360FwF {
    public final long LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C410360FwF) {
            return CheckNpe.checkEqual(((C410360FwF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RequestParams:%s,%s,%s,%s", LIZ());
    }

    public C410360FwF(int i, int i2, long j, String toUserId) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = toUserId;
        this.LIZLLL = i2;
    }
}
