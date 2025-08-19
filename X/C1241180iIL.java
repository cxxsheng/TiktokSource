package X;

import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iIL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1241180iIL {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public Long LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public Long LJIILIIL;
    public String LJIILJJIL;
    public Integer LJIILL;
    public final Map<String, Long> LJIILLIIL;

    public C1241180iIL() {
        this(false, false, 131071);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1241180iIL)) {
            return false;
        }
        C1241180iIL c1241180iIL = (C1241180iIL) obj;
        return this.LIZ == c1241180iIL.LIZ && this.LIZIZ == c1241180iIL.LIZIZ && this.LIZJ == c1241180iIL.LIZJ && this.LIZLLL == c1241180iIL.LIZLLL && this.LJ == c1241180iIL.LJ && this.LJFF == c1241180iIL.LJFF && Intrinsics.areEqual(this.LJI, c1241180iIL.LJI) && this.LJII == c1241180iIL.LJII && this.LJIIIIZZ == c1241180iIL.LJIIIIZZ && this.LJIIIZ == c1241180iIL.LJIIIZ && this.LJIIJ == c1241180iIL.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c1241180iIL.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1241180iIL.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1241180iIL.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1241180iIL.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1241180iIL.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1241180iIL.LJIILLIIL);
    }

    public final int hashCode() {
        int i = (((((((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        Long l = this.LJI;
        int iHashCode = (((((((((i + (l == null ? 0 : l.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31;
        String str = this.LJIIJJI;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l2 = this.LJIILIIL;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str3 = this.LJIILJJIL;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LJIILL;
        return ((iHashCode5 + (num != null ? num.hashCode() : 0)) * 31) + this.LJIILLIIL.hashCode();
    }

    public final String toString() {
        return "Output(isPublicJump=" + this.LIZ + ", isSecurity=" + this.LIZIZ + ", isDefaultConfig=" + this.LIZJ + ", isNotIncludeParam=" + this.LIZLLL + ", isContainExcludeParam=" + this.LJ + ", isParamValueInvalid=" + this.LJFF + ", configVersion=" + this.LJI + ", useLocalRes=" + this.LJII + ", isAllowJump=" + this.LJIIIIZZ + ", isEnableInterceptor=" + this.LJIIIZ + ", isDeepLinkAllow=" + this.LJIIJ + ", interceptReason=" + this.LJIIJJI + ", matchKey=" + this.LJIIL + ", costTime=" + this.LJIILIIL + ", skippedReason=" + this.LJIILJJIL + ", preloadType=" + this.LJIILL + ", perfInfo=" + this.LJIILLIIL + ')';
    }

    public C1241180iIL(boolean z, boolean z2, int i) {
        boolean z3;
        LinkedHashMap perfInfo;
        if ((i & 4) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        z = (i & 256) != 0 ? false : z;
        z2 = (i & 1024) != 0 ? true : z2;
        if ((i & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) != 0) {
            perfInfo = new LinkedHashMap();
        } else {
            perfInfo = null;
        }
        Intrinsics.checkNotNullParameter(perfInfo, "perfInfo");
        this.LIZ = false;
        this.LIZIZ = false;
        this.LIZJ = z3;
        this.LIZLLL = false;
        this.LJ = false;
        this.LJFF = false;
        this.LJI = null;
        this.LJII = false;
        this.LJIIIIZZ = z;
        this.LJIIIZ = false;
        this.LJIIJ = z2;
        this.LJIIJJI = null;
        this.LJIIL = null;
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
        this.LJIILL = null;
        this.LJIILLIIL = perfInfo;
    }
}
