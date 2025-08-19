package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z7i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C898710Z7i {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Set<C898770Z7o> LIZLLL;
    public final Set<String> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C898710Z7i)) {
            return false;
        }
        C898710Z7i c898710Z7i = (C898710Z7i) obj;
        return Intrinsics.areEqual(this.LIZ, c898710Z7i.LIZ) && Intrinsics.areEqual(this.LIZIZ, c898710Z7i.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c898710Z7i.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c898710Z7i.LIZLLL) && Intrinsics.areEqual(this.LJ, c898710Z7i.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        Set<String> set = this.LJ;
        return iHashCode3 + (set != null ? set.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchOptimizeResponseInfo(keyword=");
        sb.append(this.LIZ);
        sb.append(", searchSource=");
        sb.append(this.LIZIZ);
        sb.append(", scene=");
        sb.append(this.LIZJ);
        sb.append(", cardInfoList=");
        sb.append(this.LIZLLL);
        sb.append(", resultIdList=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C898710Z7i(String str, String str2, String str3, Set<C898770Z7o> cardInfoList, Set<String> set) {
        Intrinsics.checkNotNullParameter(cardInfoList, "cardInfoList");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = cardInfoList;
        this.LJ = set;
    }
}
