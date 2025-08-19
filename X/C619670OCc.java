package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OCc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C619670OCc {
    public final String LIZ;
    public final Long LIZIZ;
    public final boolean LIZJ;
    public final Map<String, String> LIZLLL;
    public final String LJ;
    public String LJFF;
    public Integer LJI;

    public C619670OCc() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C619670OCc)) {
            return false;
        }
        C619670OCc c619670OCc = (C619670OCc) obj;
        return Intrinsics.areEqual(this.LIZ, c619670OCc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c619670OCc.LIZIZ) && this.LIZJ == c619670OCc.LIZJ && Intrinsics.areEqual(this.LIZLLL, c619670OCc.LIZLLL) && Intrinsics.areEqual(this.LJ, c619670OCc.LJ) && Intrinsics.areEqual(this.LJFF, c619670OCc.LJFF) && Intrinsics.areEqual(this.LJI, c619670OCc.LJI);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Map<String, String> map = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LJI;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MarkDialogFragmentVO(url=");
        sb.append(this.LIZ);
        sb.append(", spuId=");
        sb.append(this.LIZIZ);
        sb.append(", isUseExpanded=");
        sb.append(this.LIZJ);
        sb.append(", trackParams=");
        sb.append(this.LIZLLL);
        sb.append(", sourceBtmToken=");
        sb.append(this.LJ);
        sb.append(", lynxData=");
        sb.append(this.LJFF);
        sb.append(", peekHeight=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C619670OCc(String url, Long l, boolean z, Map map, String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
        this.LIZIZ = l;
        this.LIZJ = z;
        this.LIZLLL = map;
        this.LJ = str;
        this.LJFF = null;
        this.LJI = null;
    }
}
