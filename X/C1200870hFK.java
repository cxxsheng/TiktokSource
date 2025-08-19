package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hFK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1200870hFK {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1200870hFK)) {
            return false;
        }
        C1200870hFK c1200870hFK = (C1200870hFK) obj;
        return Intrinsics.areEqual(this.LIZ, c1200870hFK.LIZ) && this.LIZIZ == c1200870hFK.LIZIZ && this.LIZJ == c1200870hFK.LIZJ && this.LIZLLL == c1200870hFK.LIZLLL && Intrinsics.areEqual(this.LJ, c1200870hFK.LJ) && Intrinsics.areEqual(this.LJFF, c1200870hFK.LJFF) && Intrinsics.areEqual(this.LJI, c1200870hFK.LJI) && Intrinsics.areEqual(this.LJII, c1200870hFK.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1200870hFK.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1200870hFK.LJIIIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        String str2 = this.LJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIIZZ;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIZ;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchEcomLoadMoreUrlRequestParam(url=");
        sb.append(this.LIZ);
        sb.append(", count=");
        sb.append(this.LIZIZ);
        sb.append(", cursor=");
        sb.append(this.LIZJ);
        sb.append(", needPersonalRecommend=");
        sb.append(this.LIZLLL);
        sb.append(", query=");
        sb.append(this.LJ);
        sb.append(", searchId=");
        sb.append(this.LJFF);
        sb.append(", ecomTheme=");
        sb.append(this.LJI);
        sb.append(", searchChannel=");
        sb.append(this.LJII);
        sb.append(", enterFrom=");
        sb.append(this.LJIIIIZZ);
        sb.append(", extra=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1200870hFK() {
        this(0, null, null, null, 0, null, 0, null, null, null);
    }

    public C1200870hFK(int i, String str, String str2, String str3, int i2, String str4, int i3, String str5, String str6, String str7) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = str5;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = str7;
    }
}
