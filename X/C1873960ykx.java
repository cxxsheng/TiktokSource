package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ykx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1873960ykx {
    public final String LIZ;
    public final double LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final double LJI;
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1873960ykx)) {
            return false;
        }
        C1873960ykx c1873960ykx = (C1873960ykx) obj;
        return Intrinsics.areEqual(this.LIZ, c1873960ykx.LIZ) && Double.compare(this.LIZIZ, c1873960ykx.LIZIZ) == 0 && Intrinsics.areEqual(this.LIZJ, c1873960ykx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1873960ykx.LIZLLL) && Intrinsics.areEqual(this.LJ, c1873960ykx.LJ) && Intrinsics.areEqual(this.LJFF, c1873960ykx.LJFF) && Double.compare(this.LJI, c1873960ykx.LJI) == 0 && Intrinsics.areEqual(this.LJII, c1873960ykx.LJII);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.LIZIZ);
        int i = (iHashCode + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.LJI);
        int i2 = (iHashCode5 + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31;
        String str5 = this.LJII;
        return i2 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnimationInfo(animationName=");
        sb.append(this.LIZ);
        sb.append(", animationDuration=");
        sb.append(this.LIZIZ);
        sb.append(", animationIterationCount=");
        sb.append(this.LIZJ);
        sb.append(", animationTimingFunction=");
        sb.append(this.LIZLLL);
        sb.append(", animationFillMode=");
        sb.append(this.LJ);
        sb.append(", animationDirection=");
        sb.append(this.LJFF);
        sb.append(", animationDelay=");
        sb.append(this.LJI);
        sb.append(", animationPlayState=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1873960ykx(String animationName, double d, String str, String str2, String str3, String str4, double d2, String str5) {
        Intrinsics.checkNotNullParameter(animationName, "animationName");
        this.LIZ = animationName;
        this.LIZIZ = d;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = d2;
        this.LJII = str5;
    }
}
