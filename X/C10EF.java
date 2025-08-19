package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10EF, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10EF {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public String LJ;
    public long LJFF;
    public Integer LJI;
    public String LJII;

    /* JADX WARN: Multi-variable type inference failed */
    public C10EF() {
        this((String) null, (String) (0 == true ? 1 : 0), 0L, (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (Integer) (0 == true ? 1 : 0), 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10EF)) {
            return false;
        }
        C10EF c10ef = (C10EF) obj;
        return Intrinsics.areEqual(this.LIZ, c10ef.LIZ) && Intrinsics.areEqual(this.LIZIZ, c10ef.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c10ef.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c10ef.LIZLLL) && Intrinsics.areEqual(this.LJ, c10ef.LJ) && this.LJFF == c10ef.LJFF && Intrinsics.areEqual(this.LJI, c10ef.LJI) && Intrinsics.areEqual(this.LJII, c10ef.LJII);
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
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Comment(bookId=");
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
        sb.append(", cid=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C10EF(String str, Integer num, String str2, String str3, String str4, String str5, long j, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = j;
        this.LJI = num;
        this.LJII = str6;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C10EF(String str, String str2, long j, String str3, String str4, String str5, Integer num, int i) {
        Integer num2 = num;
        long j2 = j;
        String str6 = str3;
        String str7 = str5;
        String str8 = str2;
        String str9 = str4;
        this((i & 1) != 0 ? null : str, (i & 64) != 0 ? null : num2, (i & 2) != 0 ? null : str8, (i & 4) != 0 ? null : str6, (i & 8) != 0 ? null : str9, (i & 16) != 0 ? null : str7, (i & 32) != 0 ? 0L : j2, (String) null);
    }
}
