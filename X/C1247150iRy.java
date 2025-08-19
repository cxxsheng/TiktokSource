package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iRy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1247150iRy {
    public final String LIZ;
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";
    public String LJ = "";
    public long LJFF = -1;
    public long LJI = -1;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1247150iRy)) {
            return false;
        }
        C1247150iRy c1247150iRy = (C1247150iRy) obj;
        return Intrinsics.areEqual(this.LIZ, c1247150iRy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1247150iRy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1247150iRy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1247150iRy.LIZLLL) && Intrinsics.areEqual(this.LJ, c1247150iRy.LJ) && this.LJFF == c1247150iRy.LJFF && this.LJI == c1247150iRy.LJI;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        long j = this.LJFF;
        int i = (iHashCode5 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJI;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomAnchorCase(caseId=");
        sb.append(this.LIZ);
        sb.append(", startTopPage=");
        sb.append(this.LIZIZ);
        sb.append(", startDescription=");
        sb.append(this.LIZLLL);
        sb.append(", stopDescription=");
        sb.append(this.LJ);
        sb.append(", startTime=");
        sb.append(this.LJFF);
        sb.append(", stopTopPage=");
        sb.append(this.LIZJ);
        sb.append(",, stopTime=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1247150iRy(String str) {
        this.LIZ = str;
    }
}
