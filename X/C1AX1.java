package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AX1, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AX1 {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1AX1)) {
            return false;
        }
        C1AX1 c1ax1 = (C1AX1) obj;
        return Intrinsics.areEqual(this.LIZ, c1ax1.LIZ) && this.LIZIZ == c1ax1.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1ax1.LIZJ);
    }

    public final int hashCode() {
        return (((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransferOpenRequest(orderNo='");
        sb.append(this.LIZ);
        sb.append("', actionType=");
        sb.append(this.LIZIZ);
        sb.append(", clientMsgId='");
        sb.append(this.LIZJ);
        sb.append("', verificationInfo='");
        sb.append(this.LIZLLL);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public C1AX1(String orderNo, int i, String clientMsgId) {
        Intrinsics.checkNotNullParameter(orderNo, "orderNo");
        Intrinsics.checkNotNullParameter(clientMsgId, "clientMsgId");
        this.LIZ = orderNo;
        this.LIZIZ = i;
        this.LIZJ = clientMsgId;
        this.LIZLLL = "";
    }
}
