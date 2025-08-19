package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nDf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1430480nDf {
    public final String LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1430480nDf)) {
            return false;
        }
        C1430480nDf c1430480nDf = (C1430480nDf) obj;
        return Intrinsics.areEqual(this.LIZ, c1430480nDf.LIZ) && this.LIZIZ == c1430480nDf.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1430480nDf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1430480nDf.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SelectMenuConfig(sessionId=");
        sb.append(this.LIZ);
        sb.append(", enableSearch=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", enterMethod=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1430480nDf(String str, boolean z, String str2) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = str2;
    }
}
