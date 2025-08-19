package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bsK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994410bsK {
    public final String LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final String LJ;
    public final Integer LJFF;
    public final String LJI;
    public final String LJII;
    public final Integer LJIIIIZZ;
    public final String LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C994410bsK)) {
            return false;
        }
        C994410bsK c994410bsK = (C994410bsK) obj;
        return Intrinsics.areEqual(this.LIZ, c994410bsK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c994410bsK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c994410bsK.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c994410bsK.LIZLLL) && Intrinsics.areEqual(this.LJ, c994410bsK.LJ) && Intrinsics.areEqual(this.LJFF, c994410bsK.LJFF) && Intrinsics.areEqual(this.LJI, c994410bsK.LJI) && Intrinsics.areEqual(this.LJII, c994410bsK.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c994410bsK.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c994410bsK.LJIIIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num5 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str5 = this.LJIIIZ;
        return iHashCode9 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopViewParams(message=");
        sb.append(this.LIZ);
        sb.append(", rectangleOffsetX=");
        sb.append(this.LIZIZ);
        sb.append(", rectangleOffsetY=");
        sb.append(this.LIZJ);
        sb.append(", arrowOffsetX=");
        sb.append(this.LIZLLL);
        sb.append(", bgColor=");
        sb.append(this.LJ);
        sb.append(", duration=");
        sb.append(this.LJFF);
        sb.append(", icon=");
        sb.append(this.LJI);
        sb.append(", anchorViewName=");
        sb.append(this.LJII);
        sb.append(", bubbleType=");
        sb.append(this.LJIIIIZZ);
        sb.append(", jsonParams=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C994410bsK(String str, Integer num, Integer num2, Integer num3, String str2, Integer num4, String str3, String str4, Integer num5, String str5) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = num3;
        this.LJ = str2;
        this.LJFF = num4;
        this.LJI = str3;
        this.LJII = str4;
        this.LJIIIIZZ = num5;
        this.LJIIIZ = str5;
    }
}
