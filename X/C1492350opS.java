package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0opS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1492350opS {
    public final String LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final Boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1492350opS)) {
            return false;
        }
        C1492350opS c1492350opS = (C1492350opS) obj;
        return Intrinsics.areEqual(this.LIZ, c1492350opS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1492350opS.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1492350opS.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1492350opS.LIZLLL) && Intrinsics.areEqual(this.LJ, c1492350opS.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.LJ;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhotoData(url=");
        sb.append(this.LIZ);
        sb.append(", uniqueId=");
        sb.append(this.LIZIZ);
        sb.append(", failureImage=");
        sb.append(this.LIZJ);
        sb.append(", placeHolderImage=");
        sb.append(this.LIZLLL);
        sb.append(", useHighQuality=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1492350opS(String url, String str, Integer num, Integer num2, Boolean bool) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
        this.LIZIZ = str;
        this.LIZJ = num;
        this.LIZLLL = num2;
        this.LJ = bool;
    }
}
