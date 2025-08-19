package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gwa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1189250gwa {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Map<String, Object> LJFF;
    public final boolean LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final C1200360hEV LJIIIZ;
    public final C1189230gwY LJIIJ;
    public final String LJIIJJI;

    public C1189250gwa() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1189250gwa)) {
            return false;
        }
        C1189250gwa c1189250gwa = (C1189250gwa) obj;
        return this.LIZ == c1189250gwa.LIZ && Intrinsics.areEqual(this.LIZIZ, c1189250gwa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1189250gwa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1189250gwa.LIZLLL) && Intrinsics.areEqual(this.LJ, c1189250gwa.LJ) && Intrinsics.areEqual(this.LJFF, c1189250gwa.LJFF) && this.LJI == c1189250gwa.LJI && Intrinsics.areEqual(this.LJII, c1189250gwa.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1189250gwa.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1189250gwa.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1189250gwa.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1189250gwa.LJIIJJI);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        String str2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, Object> map = this.LJFF;
        int iHashCode4 = (((iHashCode3 + (map == null ? 0 : map.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        String str3 = this.LJII;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIIIZZ;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        C1200360hEV c1200360hEV = this.LJIIIZ;
        int iHashCode7 = (iHashCode6 + (c1200360hEV == null ? 0 : c1200360hEV.hashCode())) * 31;
        C1189230gwY c1189230gwY = this.LJIIJ;
        int iHashCode8 = (iHashCode7 + (c1189230gwY == null ? 0 : c1189230gwY.hashCode())) * 31;
        String str5 = this.LJIIJJI;
        return iHashCode8 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        return "SearchAiRequestParams(token=" + this.LIZ + ", keyword=" + this.LIZIZ + ", searchSource=" + this.LIZJ + ", enterFrom=" + this.LIZLLL + ", clientServerExtra=" + this.LJ + ", requestParamsExtra=" + this.LJFF + ", requestFromRouter=" + this.LJI + ", enterFromGroupId=" + this.LJII + ", enterFromSecond=" + this.LJIIIIZZ + ", imageInfo=" + this.LJIIIZ + ", deepThinkInfo=" + this.LJIIJ + ", externalContentId=" + this.LJIIJJI + ')';
    }

    public C1189250gwa(int i, String keyword, String str, String enterFrom, String str2, Map map, boolean z, String str3, String str4, C1200360hEV c1200360hEV, C1189230gwY c1189230gwY, String str5, int i2) {
        i = (i2 & 1) != 0 ? C1189270gwc.LIZ.getAndIncrement() : i;
        map = (i2 & 32) != 0 ? null : map;
        z = (i2 & 64) != 0 ? false : z;
        str3 = (i2 & 128) != 0 ? null : str3;
        str4 = (i2 & 256) != 0 ? null : str4;
        c1200360hEV = (i2 & 512) != 0 ? null : c1200360hEV;
        c1189230gwY = (i2 & 1024) != 0 ? null : c1189230gwY;
        str5 = (i2 & 2048) != 0 ? null : str5;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = i;
        this.LIZIZ = keyword;
        this.LIZJ = str;
        this.LIZLLL = enterFrom;
        this.LJ = str2;
        this.LJFF = map;
        this.LJI = z;
        this.LJII = str3;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = c1200360hEV;
        this.LJIIJ = c1189230gwY;
        this.LJIIJJI = str5;
    }
}
