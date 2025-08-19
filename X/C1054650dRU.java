package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dRU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1054650dRU {
    public static final /* synthetic */ int LJI = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final Integer LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1054650dRU)) {
            return false;
        }
        C1054650dRU c1054650dRU = (C1054650dRU) obj;
        return Intrinsics.areEqual(this.LIZ, c1054650dRU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1054650dRU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1054650dRU.LIZJ) && this.LIZLLL == c1054650dRU.LIZLLL && Intrinsics.areEqual(this.LJ, c1054650dRU.LJ) && Intrinsics.areEqual(this.LJFF, c1054650dRU.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Integer num = this.LJ;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.LJFF;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiggBurySliMobParams(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", groupId=");
        sb.append(this.LIZIZ);
        sb.append(", commentId=");
        sb.append(this.LIZJ);
        sb.append(", isSuccess=");
        sb.append(this.LIZLLL);
        sb.append(", errorCode=");
        sb.append(this.LJ);
        sb.append(", errorMsg=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1054650dRU(String str, String str2, String str3, String str4, Integer num, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = z;
        this.LJ = num;
        this.LJFF = str4;
    }
}
