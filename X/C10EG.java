package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10EG, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10EG {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final long LJFF;
    public final Integer LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10EG)) {
            return false;
        }
        C10EG c10eg = (C10EG) obj;
        return Intrinsics.areEqual(this.LIZ, c10eg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c10eg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c10eg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c10eg.LIZLLL) && Intrinsics.areEqual(this.LJ, c10eg.LJ) && this.LJFF == c10eg.LJFF && Intrinsics.areEqual(this.LJI, c10eg.LJI) && Intrinsics.areEqual(this.LJII, c10eg.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c10eg.LJIIIIZZ);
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
        int iHashCode5 = str5 == null ? 0 : str5.hashCode();
        long j = this.LJFF;
        int i = (((iHashCode4 + iHashCode5) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Integer num = this.LJI;
        int iHashCode6 = (i + (num == null ? 0 : num.hashCode())) * 31;
        String str6 = this.LJII;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIIZZ;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentParams(bookId=");
        sb.append(this.LIZ);
        sb.append(", replyId=");
        sb.append(this.LIZIZ);
        sb.append(", reply2ReplyId=");
        sb.append(this.LIZJ);
        sb.append(", replyUsername=");
        sb.append(this.LIZLLL);
        sb.append(", text=");
        sb.append(this.LJ);
        sb.append(", enterTimeStamp=");
        sb.append(this.LJFF);
        sb.append(", rating=");
        sb.append(this.LJI);
        sb.append(", enterFrom=");
        sb.append(this.LJII);
        sb.append(", enterMethod=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C10EG() {
        this(0L, null, null, null, null, null, null, null, null);
    }

    public C10EG(long j, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = j;
        this.LJI = num;
        this.LJII = str6;
        this.LJIIIIZZ = str7;
    }
}
