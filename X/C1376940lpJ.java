package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lpJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376940lpJ {
    public final String LIZ = "hbget";
    public String LIZIZ = "";
    public int LIZJ = -1;
    public String LIZLLL = null;
    public String LJ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1376940lpJ)) {
            return false;
        }
        C1376940lpJ c1376940lpJ = (C1376940lpJ) obj;
        return Intrinsics.areEqual(this.LIZ, c1376940lpJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1376940lpJ.LIZIZ) && this.LIZJ == c1376940lpJ.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1376940lpJ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1376940lpJ.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("F2fRequestErrorInfo(urlType=");
        sb.append(this.LIZ);
        sb.append(", errorType=");
        sb.append(this.LIZIZ);
        sb.append(", errorCode=");
        sb.append(this.LIZJ);
        sb.append(", logId=");
        sb.append(this.LIZLLL);
        sb.append(", msg=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
