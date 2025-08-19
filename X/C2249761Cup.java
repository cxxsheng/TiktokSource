package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cup, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2249761Cup {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public long LJFF;
    public final String LJI;
    public final String LJII;
    public final UrlModel LJIIIIZZ;
    public final String LJIIIZ;
    public final UrlModel LJIIJ;
    public long LJIIJJI;
    public final Integer LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2249761Cup)) {
            return false;
        }
        C2249761Cup c2249761Cup = (C2249761Cup) obj;
        return Intrinsics.areEqual(this.LIZ, c2249761Cup.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2249761Cup.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2249761Cup.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2249761Cup.LIZLLL) && this.LJ == c2249761Cup.LJ && this.LJFF == c2249761Cup.LJFF && Intrinsics.areEqual(this.LJI, c2249761Cup.LJI) && Intrinsics.areEqual(this.LJII, c2249761Cup.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2249761Cup.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2249761Cup.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c2249761Cup.LJIIJ) && this.LJIIJJI == c2249761Cup.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c2249761Cup.LJIIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJ) * 31;
        long j = this.LJFF;
        int i = (iHashCode4 + ((int) (j ^ (j >>> 32)))) * 31;
        String str5 = this.LJI;
        int iHashCode5 = (i + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJII;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        UrlModel urlModel = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str7 = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        UrlModel urlModel2 = this.LJIIJ;
        int iHashCode9 = urlModel2 == null ? 0 : urlModel2.hashCode();
        long j2 = this.LJIIJJI;
        int i2 = (((iHashCode8 + iHashCode9) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        Integer num = this.LJIIL;
        return i2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "WebLinkCardContent(coverUrl=" + this.LIZ + ", title=" + this.LIZIZ + ", originUrl=" + this.LIZJ + ", hash=" + this.LIZLLL + ", version=" + this.LJ + ", lastRequestTime=" + this.LJFF + ", displayText=" + this.LJI + ", awemeId=" + this.LJII + ", coverUrlModel=" + this.LJIIIIZZ + ", userName=" + this.LJIIIZ + ", userAvatarUrlModel=" + this.LJIIJ + ", lastVideoRequestTime=" + this.LJIIJJI + ", flags=" + this.LJIIL + ')';
    }

    public C2249761Cup(String str, String str2, String str3, String str4, int i, long j, String str5, String str6, UrlModel urlModel, String str7, UrlModel urlModel2, Integer num, int i2) {
        Integer num2 = num;
        str5 = (i2 & 64) != 0 ? null : str5;
        str6 = (i2 & 128) != 0 ? "" : str6;
        urlModel = (i2 & 256) != 0 ? null : urlModel;
        str7 = (i2 & 512) != 0 ? null : str7;
        UrlModel urlModel3 = (i2 & 1024) == 0 ? urlModel2 : null;
        num2 = (i2 & 4096) != 0 ? 0 : num2;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = i;
        this.LJFF = j;
        this.LJI = str5;
        this.LJII = str6;
        this.LJIIIIZZ = urlModel;
        this.LJIIIZ = str7;
        this.LJIIJ = urlModel3;
        this.LJIIJJI = 0L;
        this.LJIIL = num2;
    }
}
