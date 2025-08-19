package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PAZ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PAZ {

    @SerializedName("user")
    public final C644610PAa LIZ;

    @SerializedName("pod")
    public final C0PAY LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0PAZ)) {
            return false;
        }
        C0PAZ c0paz = (C0PAZ) obj;
        return Intrinsics.areEqual(this.LIZ, c0paz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0paz.LIZIZ);
    }

    public final int hashCode() {
        C644610PAa c644610PAa = this.LIZ;
        int iHashCode = (c644610PAa == null ? 0 : c644610PAa.hashCode()) * 31;
        C0PAY c0pay = this.LIZIZ;
        return iHashCode + (c0pay != null ? c0pay.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RtcInfo(userRtcInfo=");
        sb.append(this.LIZ);
        sb.append(", podRtcInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0PAY LIZ() {
        return this.LIZIZ;
    }

    public final C644610PAa LIZIZ() {
        return this.LIZ;
    }

    public C0PAZ(C644610PAa c644610PAa, C0PAY c0pay) {
        this.LIZ = c644610PAa;
        this.LIZIZ = c0pay;
    }
}
