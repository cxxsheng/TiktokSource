package X;

import com.ss.android.ugc.aweme.miniluna.idl.base.UrlInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AQS, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AQS {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final String LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final UrlInfo LIZLLL;
    public final Boolean LJ;
    public final String LJFF;
    public final Boolean LJI;
    public final Boolean LJII = null;
    public final String LJIIIIZZ;
    public final List<String> LJIIIZ;
    public final Integer LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1AQS)) {
            return false;
        }
        C1AQS c1aqs = (C1AQS) obj;
        return Intrinsics.areEqual(this.LIZ, c1aqs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1aqs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1aqs.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1aqs.LIZLLL) && Intrinsics.areEqual(this.LJ, c1aqs.LJ) && Intrinsics.areEqual(this.LJFF, c1aqs.LJFF) && Intrinsics.areEqual(this.LJI, c1aqs.LJI) && Intrinsics.areEqual(this.LJII, c1aqs.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1aqs.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1aqs.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1aqs.LJIIJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlInfo urlInfo = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (urlInfo == null ? 0 : urlInfo.hashCode())) * 31;
        Boolean bool = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJII;
        int iHashCode8 = (iHashCode7 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str4 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num2 = this.LJIIJ;
        return iHashCode10 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "AnchorViewData(text=" + this.LIZ + ", backgroundColor=" + this.LIZIZ + ", type=" + this.LIZJ + ", iconUrlInfo=" + this.LIZLLL + ", showJumpIcon=" + this.LJ + ", link=" + this.LJFF + ", waveOn=" + this.LJI + ", requireLogin=" + this.LJII + ", purchaseId=" + this.LJIIIIZZ + ", textList=" + this.LJIIIZ + ", truncPos=" + this.LJIIJ + ')';
    }

    public C1AQS(String str, Integer num, String str2, UrlInfo urlInfo, Boolean bool, String str3, Boolean bool2, String str4, List list, Integer num2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
        this.LIZLLL = urlInfo;
        this.LJ = bool;
        this.LJFF = str3;
        this.LJI = bool2;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = list;
        this.LJIIJ = num2;
    }
}
