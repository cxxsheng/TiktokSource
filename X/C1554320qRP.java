package X;

import com.ss.android.ugc.aweme.commercialize.feed.preload.PreloadData;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qRP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554320qRP {
    public String LIZ;
    public String LIZIZ;
    public boolean LIZJ;
    public final Map<String, String> LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public Integer LJI;
    public boolean LJII;
    public PreloadData LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public String LJIILL;
    public long LJIILLIIL;
    public boolean LJIIZILJ;
    public String LJIJ;
    public final boolean LJIJI;
    public boolean LJIJJ;

    public C1554320qRP() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1554320qRP)) {
            return false;
        }
        C1554320qRP c1554320qRP = (C1554320qRP) obj;
        return Intrinsics.areEqual(this.LIZ, c1554320qRP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1554320qRP.LIZIZ) && this.LIZJ == c1554320qRP.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1554320qRP.LIZLLL) && this.LJ == c1554320qRP.LJ && this.LJFF == c1554320qRP.LJFF && Intrinsics.areEqual(this.LJI, c1554320qRP.LJI) && this.LJII == c1554320qRP.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1554320qRP.LJIIIIZZ) && this.LJIIIZ == c1554320qRP.LJIIIZ && this.LJIIJ == c1554320qRP.LJIIJ && this.LJIIJJI == c1554320qRP.LJIIJJI && this.LJIIL == c1554320qRP.LJIIL && this.LJIILIIL == c1554320qRP.LJIILIIL && this.LJIILJJIL == c1554320qRP.LJIILJJIL && Intrinsics.areEqual(this.LJIILL, c1554320qRP.LJIILL) && this.LJIILLIIL == c1554320qRP.LJIILLIIL && this.LJIIZILJ == c1554320qRP.LJIIZILJ && Intrinsics.areEqual(this.LJIJ, c1554320qRP.LJIJ) && this.LJIJI == c1554320qRP.LJIJI && this.LJIJJ == c1554320qRP.LJIJJ;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        Integer num = this.LJI;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        PreloadData preloadData = this.LJIIIIZZ;
        int iHashCode3 = (((((((((((((iHashCode2 + (preloadData == null ? 0 : preloadData.hashCode())) * 31) + this.LJIIIZ) * 31) + this.LJIIJ) * 31) + this.LJIIJJI) * 31) + this.LJIIL) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31) + (this.LJIILJJIL ? 1231 : 1237)) * 31;
        String str = this.LJIILL;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        long j = this.LJIILLIIL;
        int i = (((((iHashCode3 + iHashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.LJIIZILJ ? 1231 : 1237)) * 31;
        String str2 = this.LJIJ;
        return ((((i + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LJIJI ? 1231 : 1237)) * 31) + (this.LJIJJ ? 1231 : 1237);
    }

    public final String toString() {
        return "WebUrlData(webUrl=" + this.LIZ + ", webTitle=" + this.LIZIZ + ", hideNavBar=" + this.LIZJ + ", queryParams=" + this.LIZLLL + ", useOrdinaryWeb=" + this.LJ + ", showReport=" + this.LJFF + ", backgroundColor=" + this.LJI + ", forbiddenJump=" + this.LJII + ", preloadData=" + this.LJIIIIZZ + ", preloadWeb=" + this.LJIIIZ + ", useWebUrl=" + this.LJIIJ + ", webType=" + this.LJIIJJI + ", appAdFrom=" + this.LJIIL + ", customLandPage=" + this.LJIILIIL + ", shouldHandleAsWebTypeAd=" + this.LJIILJJIL + ", profileClickFrom=" + this.LJIILL + ", userClickTime=" + this.LJIILLIIL + ", isFromLynxLandPage=" + this.LJIIZILJ + ", secondPagePreloadChannelName=" + this.LJIJ + ", openFromSplash=" + this.LJIJI + ", enableSifH5=" + this.LJIJJ + ')';
    }

    public C1554320qRP(Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = false;
        this.LIZLLL = linkedHashMap;
        this.LJ = true;
        this.LJFF = false;
        this.LJI = null;
        this.LJII = true;
        this.LJIIIIZZ = null;
        this.LJIIIZ = 0;
        this.LJIIJ = 0;
        this.LJIIJJI = 0;
        this.LJIIL = 0;
        this.LJIILIIL = false;
        this.LJIILJJIL = false;
        this.LJIILL = null;
        this.LJIILLIIL = 0L;
        this.LJIIZILJ = false;
        this.LJIJ = null;
        this.LJIJI = false;
        this.LJIJJ = false;
    }
}
