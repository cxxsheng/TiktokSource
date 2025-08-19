package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Aqz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2196421Aqz {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final String LJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C2196421Aqz() {
        String str = null;
        this(str, str, str, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2196421Aqz)) {
            return false;
        }
        C2196421Aqz c2196421Aqz = (C2196421Aqz) obj;
        return Intrinsics.areEqual(this.LIZ, c2196421Aqz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2196421Aqz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2196421Aqz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2196421Aqz.LIZLLL) && Intrinsics.areEqual(this.LJ, c2196421Aqz.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogDownloadArtistParams(toUserId=");
        sb.append(this.LIZ);
        sb.append(", isMusician=");
        sb.append(this.LIZIZ);
        sb.append(", relationTag=");
        sb.append(this.LIZJ);
        sb.append(", lunaSongAmount=");
        sb.append(this.LIZLLL);
        sb.append(", userType=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C2196421Aqz(String str, String str2, String str3, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, null, null);
    }

    public C2196421Aqz(String str, String str2, String str3, Integer num, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = num;
        this.LJ = str4;
    }
}
