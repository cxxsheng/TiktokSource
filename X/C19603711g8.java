package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11g8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19603711g8 {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final Integer LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19603711g8)) {
            return false;
        }
        C19603711g8 c19603711g8 = (C19603711g8) obj;
        return Intrinsics.areEqual(this.LIZ, c19603711g8.LIZ) && this.LIZIZ == c19603711g8.LIZIZ && this.LIZJ == c19603711g8.LIZJ && this.LIZLLL == c19603711g8.LIZLLL && Intrinsics.areEqual(this.LJ, c19603711g8.LJ) && this.LJFF == c19603711g8.LJFF && this.LJI == c19603711g8.LJI && this.LJII == c19603711g8.LJII && this.LJIIIIZZ == c19603711g8.LJIIIIZZ;
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        Integer num = this.LJ;
        return ((((((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII) * 31) + this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadTextInfo(text=");
        sb.append(this.LIZ);
        sb.append(", textSize=");
        sb.append(this.LIZIZ);
        sb.append(", textSizeUnit=");
        sb.append(this.LIZJ);
        sb.append(", textFontWeight=");
        sb.append(this.LIZLLL);
        sb.append(", textColor=");
        sb.append(this.LJ);
        sb.append(", leftMargin=");
        sb.append(this.LJFF);
        sb.append(", rightMargin=");
        sb.append(this.LJI);
        sb.append(", topMargin=");
        sb.append(this.LJII);
        sb.append(", bottomMargin=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19603711g8() {
        this("", 0, 0, 0, null, 0, 0, 0, 0);
    }

    public C19603711g8(String text, int i, int i2, int i3, Integer num, int i4, int i5, int i6, int i7) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = text;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = num;
        this.LJFF = i4;
        this.LJI = i5;
        this.LJII = i6;
        this.LJIIIIZZ = i7;
    }
}
