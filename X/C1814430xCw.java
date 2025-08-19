package X;

import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xCw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1814430xCw {
    public final boolean LIZ;
    public final VoipStatus LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Object LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1814430xCw)) {
            return false;
        }
        C1814430xCw c1814430xCw = (C1814430xCw) obj;
        return this.LIZ == c1814430xCw.LIZ && this.LIZIZ == c1814430xCw.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1814430xCw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1814430xCw.LIZLLL) && Intrinsics.areEqual(this.LJ, c1814430xCw.LJ);
    }

    public final int hashCode() {
        int iHashCode = (((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        Object obj = this.LJ;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EndStateExtraData(syncData=");
        sb.append(this.LIZ);
        sb.append(", voipStatus=");
        sb.append(this.LIZIZ);
        sb.append(", endReason=");
        sb.append(this.LIZJ);
        sb.append(", subEndReason=");
        sb.append(this.LIZLLL);
        sb.append(", extra=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1814430xCw(boolean z, VoipStatus voipStatus, String endReason, String subEndReason, Object obj) {
        Intrinsics.checkNotNullParameter(voipStatus, "voipStatus");
        Intrinsics.checkNotNullParameter(endReason, "endReason");
        Intrinsics.checkNotNullParameter(subEndReason, "subEndReason");
        this.LIZ = z;
        this.LIZIZ = voipStatus;
        this.LIZJ = endReason;
        this.LIZLLL = subEndReason;
        this.LJ = obj;
    }
}
