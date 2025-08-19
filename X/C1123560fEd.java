package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fEd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1123560fEd {
    public String LIZ;
    public Integer LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public Integer LJ;
    public String LJFF;
    public String LJI;

    public C1123560fEd() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1123560fEd)) {
            return false;
        }
        C1123560fEd c1123560fEd = (C1123560fEd) obj;
        return Intrinsics.areEqual(this.LIZ, c1123560fEd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1123560fEd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1123560fEd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1123560fEd.LIZLLL) && Intrinsics.areEqual(this.LJ, c1123560fEd.LJ) && Intrinsics.areEqual(this.LJFF, c1123560fEd.LJFF) && Intrinsics.areEqual(this.LJI, c1123560fEd.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CrossDiversionParams(buoyTitle=");
        sb.append(this.LIZ);
        sb.append(", buoyIsClose=");
        sb.append(this.LIZIZ);
        sb.append(", crossDiversion=");
        sb.append(this.LIZJ);
        sb.append(", backSchema=");
        sb.append(this.LIZLLL);
        sb.append(", showType=");
        sb.append(this.LJ);
        sb.append(", logExtra=");
        sb.append(this.LJFF);
        sb.append(", aid=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1123560fEd(int i) {
        this.LIZ = "返回";
        this.LIZIZ = 1;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = 1;
        this.LJFF = null;
        this.LJI = null;
    }
}
