package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08cg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2198708cg {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final List<String> LJFF;
    public final String LJI;
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2198708cg)) {
            return false;
        }
        C2198708cg c2198708cg = (C2198708cg) obj;
        return Intrinsics.areEqual(this.LIZ, c2198708cg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2198708cg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2198708cg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2198708cg.LIZLLL) && Intrinsics.areEqual(this.LJ, c2198708cg.LJ) && Intrinsics.areEqual(this.LJFF, c2198708cg.LJFF) && Intrinsics.areEqual(this.LJI, c2198708cg.LJI) && Intrinsics.areEqual(this.LJII, c2198708cg.LJII);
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
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<String> list = this.LJFF;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJII;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RateItemVO(nickname=");
        sb.append(this.LIZ);
        sb.append(", avatarUrl=");
        sb.append(this.LIZIZ);
        sb.append(", userLevelUrl=");
        sb.append(this.LIZJ);
        sb.append(", userRateUrl=");
        sb.append(this.LIZLLL);
        sb.append(", content=");
        sb.append(this.LJ);
        sb.append(", imageList=");
        sb.append(this.LJFF);
        sb.append(", uid=");
        sb.append(this.LJI);
        sb.append(", itemId=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2198708cg() {
        this(null, null, null, null, null, null, null, null);
    }

    public C2198708cg(String str, String str2, String str3, String str4, String str5, List<String> list, String str6, String str7) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = list;
        this.LJI = str6;
        this.LJII = str7;
    }
}
