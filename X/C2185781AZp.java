package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AZp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2185781AZp {
    public final int LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final Long LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2185781AZp)) {
            return false;
        }
        C2185781AZp c2185781AZp = (C2185781AZp) obj;
        return this.LIZ == c2185781AZp.LIZ && Intrinsics.areEqual(this.LIZIZ, c2185781AZp.LIZIZ) && this.LIZJ == c2185781AZp.LIZJ && Intrinsics.areEqual(this.LIZLLL, c2185781AZp.LIZLLL) && Intrinsics.areEqual(this.LJ, c2185781AZp.LJ) && Intrinsics.areEqual(this.LJFF, c2185781AZp.LJFF);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.LJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str3 = this.LJFF;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrderSideBarData(statusCode=");
        sb.append(this.LIZ);
        sb.append(", showCountDesc=");
        sb.append(this.LIZIZ);
        sb.append(", showIconTag=");
        sb.append(this.LIZJ);
        sb.append(", orderListSchema=");
        sb.append(this.LIZLLL);
        sb.append(", tabId=");
        sb.append(this.LJ);
        sb.append(", bubbleMessage=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2185781AZp(int i, String str, boolean z, String str2, Long l, String str3) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = str2;
        this.LJ = l;
        this.LJFF = str3;
    }
}
