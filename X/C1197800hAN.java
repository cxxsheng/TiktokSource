package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hAN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1197800hAN {
    public String LIZ;
    public Integer LIZIZ;
    public final String LIZJ;
    public final CommodityResultParam LIZLLL;
    public String LJ;
    public String LJFF;

    public C1197800hAN() {
        this(null, null, null, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1197800hAN)) {
            return false;
        }
        C1197800hAN c1197800hAN = (C1197800hAN) obj;
        return Intrinsics.areEqual(this.LIZ, c1197800hAN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1197800hAN.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1197800hAN.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1197800hAN.LIZLLL) && Intrinsics.areEqual(this.LJ, c1197800hAN.LJ) && Intrinsics.areEqual(this.LJFF, c1197800hAN.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        CommodityResultParam commodityResultParam = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (commodityResultParam == null ? 0 : commodityResultParam.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SelectEntity(detection=");
        sb.append(this.LIZ);
        sb.append(", index=");
        sb.append(this.LIZIZ);
        sb.append(", enterMethod=");
        sb.append(this.LIZJ);
        sb.append(", sortParams=");
        sb.append(this.LIZLLL);
        sb.append(", queryId=");
        sb.append(this.LJ);
        sb.append(", tosId=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1197800hAN(String str, Integer num, String str2, int i) {
        str = (i & 1) != 0 ? null : str;
        num = (i & 2) != 0 ? null : num;
        str2 = (i & 4) != 0 ? null : str2;
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }
}
