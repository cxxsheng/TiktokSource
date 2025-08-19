package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eRG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1092950eRG {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ = "mini_luna";
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1092950eRG)) {
            return false;
        }
        C1092950eRG c1092950eRG = (C1092950eRG) obj;
        return Intrinsics.areEqual(this.LIZ, c1092950eRG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1092950eRG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1092950eRG.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1092950eRG.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareReportInfo(objectId=");
        sb.append(this.LIZ);
        sb.append(", ownerId=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", lunaMusicOwners=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1092950eRG(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZLLL = str3;
    }
}
