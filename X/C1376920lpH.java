package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lpH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376920lpH {
    public final String LIZ;
    public String LIZIZ;
    public int LIZJ;
    public String LIZLLL;
    public String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1376920lpH)) {
            return false;
        }
        C1376920lpH c1376920lpH = (C1376920lpH) obj;
        return Intrinsics.areEqual(this.LIZ, c1376920lpH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1376920lpH.LIZIZ) && this.LIZJ == c1376920lpH.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1376920lpH.LIZLLL) && Intrinsics.areEqual(this.LJ, c1376920lpH.LJ);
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

    public C1376920lpH(String urlType) {
        Intrinsics.checkNotNullParameter(urlType, "urlType");
        this.LIZ = urlType;
        this.LIZIZ = "";
        this.LIZJ = -1;
        this.LIZLLL = null;
        this.LJ = null;
    }
}
