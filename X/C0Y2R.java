package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y2R, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y2R {
    public String LIZ;
    public final String LIZIZ;
    public Integer LIZJ;
    public final String LIZLLL;
    public final Integer LJ;
    public String LJFF;
    public String LJI;
    public final String LJII;
    public boolean LJIIIIZZ;

    public C0Y2R() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0Y2R)) {
            return false;
        }
        C0Y2R c0y2r = (C0Y2R) obj;
        return Intrinsics.areEqual(this.LIZ, c0y2r.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0y2r.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0y2r.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0y2r.LIZLLL) && Intrinsics.areEqual(this.LJ, c0y2r.LJ) && Intrinsics.areEqual(this.LJFF, c0y2r.LJFF) && Intrinsics.areEqual(this.LJI, c0y2r.LJI) && Intrinsics.areEqual(this.LJII, c0y2r.LJII) && this.LJIIIIZZ == c0y2r.LJIIIIZZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJII;
        return ((iHashCode7 + (str6 != null ? str6.hashCode() : 0)) * 31) + (this.LJIIIIZZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomBarData(bottomBarType=");
        sb.append(this.LIZ);
        sb.append(", iconUrl=");
        sb.append(this.LIZIZ);
        sb.append(", iconResourceId=");
        sb.append(this.LIZJ);
        sb.append(", arrowIconUrl=");
        sb.append(this.LIZLLL);
        sb.append(", arrowIconResourceId=");
        sb.append(this.LJ);
        sb.append(", headerText=");
        sb.append(this.LJFF);
        sb.append(", tailText=");
        sb.append(this.LJI);
        sb.append(", schema=");
        sb.append(this.LJII);
        sb.append(", needDivider=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0Y2R(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = true;
    }
}
