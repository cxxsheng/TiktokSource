package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qV0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1556550qV0 {
    public long LIZ;
    public String LIZIZ;
    public long LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public int LJIIJ;
    public List<String> LJIIJJI;
    public Aweme LJIIL;

    public C1556550qV0() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1556550qV0)) {
            return false;
        }
        C1556550qV0 c1556550qV0 = (C1556550qV0) obj;
        return this.LIZ == c1556550qV0.LIZ && Intrinsics.areEqual(this.LIZIZ, c1556550qV0.LIZIZ) && this.LIZJ == c1556550qV0.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1556550qV0.LIZLLL) && Intrinsics.areEqual(this.LJ, c1556550qV0.LJ) && Intrinsics.areEqual(this.LJFF, c1556550qV0.LJFF) && Intrinsics.areEqual(this.LJI, c1556550qV0.LJI) && Intrinsics.areEqual(this.LJII, c1556550qV0.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1556550qV0.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1556550qV0.LJIIIZ) && this.LJIIJ == c1556550qV0.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c1556550qV0.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1556550qV0.LJIIL);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j2 = this.LIZJ;
        int i2 = (((i + iHashCode) * 31) + ((int) ((j2 >>> 32) ^ j2))) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (i2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJII;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIIZ;
        int iHashCode8 = (((iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31) + this.LJIIJ) * 31;
        List<String> list = this.LJIIJJI;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        Aweme aweme = this.LJIIL;
        return iHashCode9 + (aweme != null ? aweme.hashCode() : 0);
    }

    public final String toString() {
        return "AdInfo(creativeId=" + this.LIZ + ", logExtra=" + this.LIZIZ + ", groupId=" + this.LIZJ + ", openUrl=" + this.LIZLLL + ", webUrl=" + this.LJ + ", webTitle=" + this.LJFF + ", downloadUrl=" + this.LJI + ", packageName=" + this.LJII + ", appName=" + this.LJIIIIZZ + ", adType=" + this.LJIIIZ + ", adSystemOrigin=" + this.LJIIJ + ", clickTrackUrlList=" + this.LJIIJJI + ", aweme=" + this.LJIIL + ')';
    }

    public C1556550qV0(int i) {
        this.LIZ = 0L;
        this.LIZIZ = null;
        this.LIZJ = 0L;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = 0;
        this.LJIIJJI = null;
        this.LJIIL = null;
    }
}
