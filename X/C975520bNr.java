package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bNr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C975520bNr {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final long LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C975520bNr)) {
            return false;
        }
        C975520bNr c975520bNr = (C975520bNr) obj;
        return Intrinsics.areEqual(this.LIZ, c975520bNr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c975520bNr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c975520bNr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c975520bNr.LIZLLL) && Intrinsics.areEqual(this.LJ, c975520bNr.LJ) && this.LJFF == c975520bNr.LJFF;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        long j = this.LJFF;
        return iHashCode5 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Record(feedType=");
        sb.append(this.LIZ);
        sb.append(", id=");
        sb.append(this.LIZIZ);
        sb.append(", brand=");
        sb.append(this.LIZJ);
        sb.append(", catel3=");
        sb.append(this.LIZLLL);
        sb.append(", oneId=");
        sb.append(this.LJ);
        sb.append(", timeStamp=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C975520bNr(String feedType, String str, String str2, String str3, String str4, long j) {
        Intrinsics.checkNotNullParameter(feedType, "feedType");
        this.LIZ = feedType;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = j;
    }
}
