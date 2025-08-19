package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AX0, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AX0 {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1AX0) {
            return CheckNpe.checkEqual(((C1AX0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TransferPayStatusRequest:%s,%s,%s", LIZ());
    }

    public C1AX0(String orderNum, long j, String clientMsgId) {
        Intrinsics.checkNotNullParameter(orderNum, "orderNum");
        Intrinsics.checkNotNullParameter(clientMsgId, "clientMsgId");
        this.LIZ = orderNum;
        this.LIZIZ = j;
        this.LIZJ = clientMsgId;
    }
}
