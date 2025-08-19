package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gW5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1172820gW5 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1172820gW5)) {
            return false;
        }
        C1172820gW5 c1172820gW5 = (C1172820gW5) obj;
        return Intrinsics.areEqual(this.LIZ, c1172820gW5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1172820gW5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1172820gW5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1172820gW5.LIZLLL) && Intrinsics.areEqual(this.LJ, c1172820gW5.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VosResultParam(queryId=");
        sb.append(this.LIZ);
        sb.append(", rawQuery=");
        sb.append(this.LIZIZ);
        sb.append(", searchId=");
        sb.append(this.LIZJ);
        sb.append(", searchPosition=");
        sb.append(this.LIZLLL);
        sb.append(", enterType=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1172820gW5(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
