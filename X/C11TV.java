package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11TV, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11TV {
    public final String LIZ;
    public final C19603711g8 LIZIZ;
    public final C19603711g8 LIZJ;
    public final C11TW LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;
    public final Integer LJI;
    public final Integer LJII;
    public final Integer LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11TV)) {
            return false;
        }
        C11TV c11tv = (C11TV) obj;
        return Intrinsics.areEqual(this.LIZ, c11tv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c11tv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c11tv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c11tv.LIZLLL) && Intrinsics.areEqual(this.LJ, c11tv.LJ) && Intrinsics.areEqual(this.LJFF, c11tv.LJFF) && Intrinsics.areEqual(this.LJI, c11tv.LJI) && Intrinsics.areEqual(this.LJII, c11tv.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c11tv.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C19603711g8 c19603711g8 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c19603711g8 == null ? 0 : c19603711g8.hashCode())) * 31;
        C19603711g8 c19603711g82 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c19603711g82 == null ? 0 : c19603711g82.hashCode())) * 31;
        C11TW c11tw = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c11tw == null ? 0 : c11tw.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJII;
        int iHashCode8 = (iHashCode7 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJIIIIZZ;
        return iHashCode8 + (num5 != null ? num5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadButtonInfo(statusName=");
        sb.append(this.LIZ);
        sb.append(", mainText=");
        sb.append(this.LIZIZ);
        sb.append(", subText=");
        sb.append(this.LIZJ);
        sb.append(", mainTextPrefixIcon=");
        sb.append(this.LIZLLL);
        sb.append(", backgroundColor=");
        sb.append(this.LJ);
        sb.append(", backgroundRadius=");
        sb.append(this.LJFF);
        sb.append(", progressBackgroundColor=");
        sb.append(this.LJI);
        sb.append(", progressColor=");
        sb.append(this.LJII);
        sb.append(", progressRadius=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C11TV() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public C11TV(String str, C19603711g8 c19603711g8, C19603711g8 c19603711g82, C11TW c11tw, Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        this.LIZ = str;
        this.LIZIZ = c19603711g8;
        this.LIZJ = c19603711g82;
        this.LIZLLL = c11tw;
        this.LJ = num;
        this.LJFF = num2;
        this.LJI = num3;
        this.LJII = num4;
        this.LJIIIIZZ = num5;
    }
}
