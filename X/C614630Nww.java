package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nww, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C614630Nww {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Date LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C614630Nww)) {
            return false;
        }
        C614630Nww c614630Nww = (C614630Nww) obj;
        return this.LIZ == c614630Nww.LIZ && Intrinsics.areEqual(this.LIZIZ, c614630Nww.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c614630Nww.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c614630Nww.LIZLLL) && Intrinsics.areEqual(this.LJ, c614630Nww.LJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Date date = this.LJ;
        return iHashCode3 + (date != null ? date.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowSearchHistoryDTO(id=");
        sb.append(this.LIZ);
        sb.append(", userId=");
        sb.append(this.LIZIZ);
        sb.append(", storeId=");
        sb.append(this.LIZJ);
        sb.append(", keyWord=");
        sb.append(this.LIZLLL);
        sb.append(", timestamp=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C614630Nww(long j, String str, String str2, String str3, Date date) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = date;
    }
}
