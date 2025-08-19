package X;

import O.O;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c8F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004280c8F {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public String LJII;
    public int LJIIIIZZ;
    public String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public final int LJIILLIIL;

    public C1004280c8F() {
        this(0, 0, 0, 0, 0, 0, null, null, 0, 131071);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1004280c8F)) {
            return false;
        }
        C1004280c8F c1004280c8F = (C1004280c8F) obj;
        return this.LIZ == c1004280c8F.LIZ && this.LIZIZ == c1004280c8F.LIZIZ && this.LIZJ == c1004280c8F.LIZJ && this.LIZLLL == c1004280c8F.LIZLLL && this.LJ == c1004280c8F.LJ && this.LJFF == c1004280c8F.LJFF && this.LJI == c1004280c8F.LJI && Intrinsics.areEqual(this.LJII, c1004280c8F.LJII) && this.LJIIIIZZ == c1004280c8F.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1004280c8F.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1004280c8F.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1004280c8F.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1004280c8F.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1004280c8F.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1004280c8F.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1004280c8F.LJIILL) && this.LJIILLIIL == c1004280c8F.LJIILLIIL;
    }

    public final int hashCode() {
        int i = ((((((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31;
        String str = this.LJII;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.LJIIIIZZ) * 31;
        String str2 = this.LJIIIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIJJI;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIL;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIILIIL;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIILJJIL;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIILL;
        return ((iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31) + this.LJIILLIIL;
    }

    public final String toString() {
        return O.C("NearbyFeedRequest(queryType=", Integer.valueOf(this.LIZ), ", feedType=", Integer.valueOf(this.LIZIZ), ", pullType=", Integer.valueOf(this.LIZJ), ", feedStyle=", Integer.valueOf(this.LIZLLL), ", curNearbyDistance=", Integer.valueOf(this.LJ), ", from=", Integer.valueOf(this.LJFF), ", scene=", Integer.valueOf(this.LJI), ", insertAwemeIds=", this.LJII, ", insertType=", Integer.valueOf(this.LJIIIIZZ), ", toSecondaryVideoId=", this.LJIIIZ, ", feedScopes=", this.LJIIJ, ", poiId=", this.LJIIJJI, ", nearbyTabBubbleMessage=", this.LJIIL, ", fromNearbyTransExtra=", this.LJIILIIL, ", localCacheAwemeIds=", this.LJIILJJIL, ", deliveryInfo=", this.LJIILL, ", switchPullType=", Integer.valueOf(this.LJIILLIIL), ')');
    }

    public C1004280c8F(int i, int i2, int i3, int i4, int i5, int i6, String str, String str2, int i7, int i8) {
        String str3;
        i = (i8 & 1) != 0 ? 0 : i;
        i2 = (i8 & 2) != 0 ? 0 : i2;
        i3 = (i8 & 4) != 0 ? 0 : i3;
        i4 = (i8 & 8) != 0 ? 0 : i4;
        i5 = (i8 & 32) != 0 ? 0 : i5;
        i6 = (i8 & 64) != 0 ? 0 : i6;
        if ((i8 & 128) != 0) {
            str3 = "";
        } else {
            str3 = null;
        }
        String str4 = (i8 & 512) == 0 ? null : "";
        str = (i8 & 1024) != 0 ? null : str;
        str2 = (i8 & 2048) != 0 ? null : str2;
        i7 = (i8 & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) != 0 ? 0 : i7;
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = 0;
        this.LJFF = i5;
        this.LJI = i6;
        this.LJII = str3;
        this.LJIIIIZZ = 0;
        this.LJIIIZ = str4;
        this.LJIIJ = str;
        this.LJIIJJI = str2;
        this.LJIIL = null;
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
        this.LJIILL = null;
        this.LJIILLIIL = i7;
    }
}
