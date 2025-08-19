package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xxu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1843550xxu {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;
    public final Integer LJI;

    public C1843550xxu() {
        this(null, null, null, null, null, null, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1843550xxu)) {
            return false;
        }
        C1843550xxu c1843550xxu = (C1843550xxu) obj;
        return Intrinsics.areEqual(this.LIZ, c1843550xxu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1843550xxu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1843550xxu.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1843550xxu.LIZLLL) && Intrinsics.areEqual(this.LJ, c1843550xxu.LJ) && Intrinsics.areEqual(this.LJFF, c1843550xxu.LJFF) && Intrinsics.areEqual(this.LJI, c1843550xxu.LJI);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.LJI;
        return iHashCode6 + (num7 != null ? num7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShortShowTypeUIConfig(avatarSizeDp=");
        sb.append(this.LIZ);
        sb.append(", titleTextSizeSp=");
        sb.append(this.LIZIZ);
        sb.append(", btnTextSizeSp=");
        sb.append(this.LIZJ);
        sb.append(", cellHeightDp=");
        sb.append(this.LIZLLL);
        sb.append(", btnTextMinHeightDp=");
        sb.append(this.LJ);
        sb.append(", btnTextMinWidthDp=");
        sb.append(this.LJFF);
        sb.append(", btnTextPaddingDp=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1843550xxu(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, int i) {
        num = (i & 1) != 0 ? null : num;
        num2 = (i & 2) != 0 ? null : num2;
        num3 = (i & 4) != 0 ? null : num3;
        num4 = (i & 8) != 0 ? null : num4;
        num5 = (i & 32) != 0 ? null : num5;
        num6 = (i & 64) != 0 ? null : num6;
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = null;
        this.LJFF = num5;
        this.LJI = num6;
    }
}
