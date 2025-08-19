package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01O9, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01O9 {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("message")
    public final String LIZIZ;

    @SerializedName("rpc_gateway_status_code")
    public final int LIZJ;

    @SerializedName("rpc_gateway_status_message")
    public final String LIZLLL;

    @SerializedName("date")
    public final C01LQ LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01O9)) {
            return false;
        }
        C01O9 c01o9 = (C01O9) obj;
        return this.LIZ == c01o9.LIZ && Intrinsics.areEqual(this.LIZIZ, c01o9.LIZIZ) && this.LIZJ == c01o9.LIZJ && Intrinsics.areEqual(this.LIZLLL, c01o9.LIZLLL) && Intrinsics.areEqual(this.LJ, c01o9.LJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C01LQ c01lq = this.LJ;
        return iHashCode2 + (c01lq != null ? c01lq.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AICreationQueueCancelResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", statusCodeGateway=");
        sb.append(this.LIZJ);
        sb.append(", statusMsgGateway=");
        sb.append(this.LIZLLL);
        sb.append(", data=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C01O9() {
        this(-1, null, -1, null, null);
    }

    public C01O9(int i, String str, int i2, String str2, C01LQ c01lq) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = i2;
        this.LIZLLL = str2;
        this.LJ = c01lq;
    }
}
