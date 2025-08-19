package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.149p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202614149p {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final UrlModel LJ;
    public final String LJFF;
    public final boolean LJI;
    public final long LJII;
    public final int LJIIIIZZ;
    public final String LJIIIZ;
    public Integer LJIIJ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C202614149p)) {
            return false;
        }
        C202614149p c202614149p = (C202614149p) obj;
        return Intrinsics.areEqual(this.LIZ, c202614149p.LIZ) && this.LIZIZ == c202614149p.LIZIZ && Intrinsics.areEqual(this.LIZJ, c202614149p.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c202614149p.LIZLLL) && Intrinsics.areEqual(this.LJ, c202614149p.LJ) && Intrinsics.areEqual(this.LJFF, c202614149p.LJFF) && this.LJI == c202614149p.LJI && this.LJII == c202614149p.LJII && this.LJIIIIZZ == c202614149p.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c202614149p.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c202614149p.LJIIJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        UrlModel urlModel = this.LJ;
        int iHashCode4 = (iHashCode3 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        int i = this.LJI ? 1231 : 1237;
        long j = this.LJII;
        int i2 = (((((iHashCode5 + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LJIIIIZZ) * 31;
        String str5 = this.LJIIIZ;
        int iHashCode6 = (i2 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.LJIIJ;
        return iHashCode6 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "KolVideoCardVO(awemeId=" + this.LIZ + ", awemeType=" + this.LIZIZ + ", cover=" + this.LIZJ + ", cardTitle=" + this.LIZLLL + ", avatarUrl=" + this.LJ + ", nickName=" + this.LJFF + ", isDigged=" + this.LJI + ", diggCount=" + this.LJII + ", videoDuration=" + this.LJIIIIZZ + ", authorId=" + this.LJIIIZ + ", sourceType=" + this.LJIIJ + ')';
    }

    public C202614149p(String str, int i, String str2, String str3, UrlModel urlModel, String str4, boolean z, long j, int i2, String str5) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = urlModel;
        this.LJFF = str4;
        this.LJI = z;
        this.LJII = j;
        this.LJIIIIZZ = i2;
        this.LJIIIZ = str5;
    }
}
