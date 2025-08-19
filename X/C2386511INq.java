package X;

import androidx.core.view.ViewCompat;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1INq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2386511INq {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final long LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final long LJIIIZ;
    public final int LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final int LJIILL;
    public final int LJIILLIIL;
    public final long LJIIZILJ;
    public final long LJIJ;
    public int LJIJI;
    public final Map<String, Object> LJIJJ;
    public final Map<String, Object> LJIJJLI;
    public final Map<String, String> LJIL;
    public final String LJJ;
    public final TabRouteConfig LJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2386511INq)) {
            return false;
        }
        C2386511INq c2386511INq = (C2386511INq) obj;
        return Intrinsics.areEqual(this.LIZ, c2386511INq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2386511INq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2386511INq.LIZJ) && this.LIZLLL == c2386511INq.LIZLLL && this.LJ == c2386511INq.LJ && Intrinsics.areEqual(this.LJFF, c2386511INq.LJFF) && this.LJI == c2386511INq.LJI && Intrinsics.areEqual(this.LJII, c2386511INq.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2386511INq.LJIIIIZZ) && this.LJIIIZ == c2386511INq.LJIIIZ && this.LJIIJ == c2386511INq.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c2386511INq.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c2386511INq.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c2386511INq.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c2386511INq.LJIILJJIL) && this.LJIILL == c2386511INq.LJIILL && this.LJIILLIIL == c2386511INq.LJIILLIIL && this.LJIIZILJ == c2386511INq.LJIIZILJ && this.LJIJ == c2386511INq.LJIJ && this.LJIJI == c2386511INq.LJIJI && Intrinsics.areEqual(this.LJIJJ, c2386511INq.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, c2386511INq.LJIJJLI) && Intrinsics.areEqual(this.LJIL, c2386511INq.LJIL) && Intrinsics.areEqual(this.LJJ, c2386511INq.LJJ) && Intrinsics.areEqual(this.LJJI, c2386511INq.LJJI);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        long j = this.LIZLLL;
        int iHashCode2 = (((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LJ) * 31) + this.LJFF.hashCode()) * 31;
        long j2 = this.LJI;
        int iHashCode3 = (((((iHashCode2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        long j3 = this.LJIIIZ;
        int iHashCode4 = (((((((((((((((iHashCode3 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.LJIIJ) * 31) + this.LJIIJJI.hashCode()) * 31) + this.LJIIL.hashCode()) * 31) + this.LJIILIIL.hashCode()) * 31) + this.LJIILJJIL.hashCode()) * 31) + this.LJIILL) * 31) + this.LJIILLIIL) * 31;
        long j4 = this.LJIIZILJ;
        int i = (iHashCode4 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.LJIJ;
        int i2 = (((i + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.LJIJI) * 31;
        Map<String, Object> map = this.LJIJJ;
        int iHashCode5 = (i2 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.LJIJJLI;
        int iHashCode6 = (iHashCode5 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, String> map3 = this.LJIL;
        int iHashCode7 = (iHashCode6 + (map3 == null ? 0 : map3.hashCode())) * 31;
        String str = this.LJJ;
        int iHashCode8 = (iHashCode7 + (str == null ? 0 : str.hashCode())) * 31;
        TabRouteConfig tabRouteConfig = this.LJJI;
        return iHashCode8 + (tabRouteConfig != null ? tabRouteConfig.hashCode() : 0);
    }

    public final String toString() {
        return "HomePageTabStayTimeEvent(tabId=" + this.LIZ + ", enterFrom=" + this.LIZIZ + ", enterMethod=" + this.LIZJ + ", startTime=" + this.LIZLLL + ", hasRedPoint=" + this.LJ + ", dotId=" + this.LJFF + ", lastRedDotTime=" + this.LJI + ", bubbleId=" + this.LJII + ", bubbleType=" + this.LJIIIIZZ + ", lastBubbleTime=" + this.LJIIIZ + ", hasForeignization=" + this.LJIIJ + ", foreignizationType=" + this.LJIIJJI + ", dotText=" + this.LJIIL + ", hpDotNum=" + this.LJIILIIL + ", dotType=" + this.LJIILJJIL + ", tab_order=" + this.LJIILL + ", hp_anchor_order=" + this.LJIILLIIL + ", enterBackgroundTimestamp=" + this.LJIIZILJ + ", backgroundDurationMs=" + this.LJIJ + ", sessionNumber=" + this.LJIJI + ", dotMobExtra=" + this.LJIJJ + ", bubbleMobExtra=" + this.LJIJJLI + ", params=" + this.LJIL + ", landingStrategyId=" + this.LJJ + ", tabRouteConfig=" + this.LJJI + ')';
    }

    public /* synthetic */ C2386511INq(String str, String str2, String str3, long j, int i, String str4, long j2, String str5, String str6, long j3, int i2, String str7, String str8, String str9, String str10, int i3, int i4, Map map, Map map2, Map map3, TabRouteConfig tabRouteConfig) {
        this(str, str2, str3, j, i, str4, j2, str5, str6, j3, i2, str7, str8, str9, str10, i3, i4, 0L, 0L, 0, map, map2, map3, null, tabRouteConfig);
    }

    public static C2386511INq LIZ(C2386511INq c2386511INq, String str, String str2, String str3, long j, int i, String str4, long j2, String str5, long j3, int i2, String str6, String str7, String str8, String str9, int i3, int i4, long j4, long j5, Map map, Map map2, Map map3, String str10, int i5) {
        String bubbleType;
        int i6;
        TabRouteConfig tabRouteConfig;
        String str11 = str10;
        String foreignizationType = str6;
        Map map4 = map3;
        long j6 = j3;
        Map map5 = map;
        int i7 = i4;
        String enterFrom = str2;
        String dotType = str9;
        long j7 = j4;
        String dotId = str4;
        Map map6 = map2;
        int i8 = i;
        int i9 = i2;
        int i10 = i3;
        String hpDotNum = str8;
        long j8 = j;
        String bubbleId = str5;
        String dotText = str7;
        long j9 = j2;
        String enterMethod = str3;
        long j10 = j5;
        String tabId = str;
        if ((i5 & 1) != 0) {
            tabId = c2386511INq.LIZ;
        }
        if ((i5 & 2) != 0) {
            enterFrom = c2386511INq.LIZIZ;
        }
        if ((i5 & 4) != 0) {
            enterMethod = c2386511INq.LIZJ;
        }
        if ((i5 & 8) != 0) {
            j8 = c2386511INq.LIZLLL;
        }
        if ((i5 & 16) != 0) {
            i8 = c2386511INq.LJ;
        }
        if ((i5 & 32) != 0) {
            dotId = c2386511INq.LJFF;
        }
        if ((i5 & 64) != 0) {
            j9 = c2386511INq.LJI;
        }
        if ((i5 & 128) != 0) {
            bubbleId = c2386511INq.LJII;
        }
        if ((i5 & 256) != 0) {
            bubbleType = c2386511INq.LJIIIIZZ;
        } else {
            bubbleType = null;
        }
        if ((i5 & 512) != 0) {
            j6 = c2386511INq.LJIIIZ;
        }
        if ((i5 & 1024) != 0) {
            i9 = c2386511INq.LJIIJ;
        }
        if ((i5 & 2048) != 0) {
            foreignizationType = c2386511INq.LJIIJJI;
        }
        if ((i5 & 4096) != 0) {
            dotText = c2386511INq.LJIIL;
        }
        if ((i5 & 8192) != 0) {
            hpDotNum = c2386511INq.LJIILIIL;
        }
        if ((i5 & 16384) != 0) {
            dotType = c2386511INq.LJIILJJIL;
        }
        if ((32768 & i5) != 0) {
            i10 = c2386511INq.LJIILL;
        }
        if ((65536 & i5) != 0) {
            i7 = c2386511INq.LJIILLIIL;
        }
        if ((131072 & i5) != 0) {
            j7 = c2386511INq.LJIIZILJ;
        }
        if ((262144 & i5) != 0) {
            j10 = c2386511INq.LJIJ;
        }
        if ((524288 & i5) != 0) {
            i6 = c2386511INq.LJIJI;
        } else {
            i6 = 0;
        }
        if ((1048576 & i5) != 0) {
            map5 = c2386511INq.LJIJJ;
        }
        if ((2097152 & i5) != 0) {
            map6 = c2386511INq.LJIJJLI;
        }
        if ((4194304 & i5) != 0) {
            map4 = c2386511INq.LJIL;
        }
        if ((8388608 & i5) != 0) {
            str11 = c2386511INq.LJJ;
        }
        if ((i5 & ViewCompat.MEASURED_STATE_TOO_SMALL) != 0) {
            tabRouteConfig = c2386511INq.LJJI;
        } else {
            tabRouteConfig = null;
        }
        c2386511INq.getClass();
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(dotId, "dotId");
        Intrinsics.checkNotNullParameter(bubbleId, "bubbleId");
        Intrinsics.checkNotNullParameter(bubbleType, "bubbleType");
        Intrinsics.checkNotNullParameter(foreignizationType, "foreignizationType");
        Intrinsics.checkNotNullParameter(dotText, "dotText");
        Intrinsics.checkNotNullParameter(hpDotNum, "hpDotNum");
        Intrinsics.checkNotNullParameter(dotType, "dotType");
        return new C2386511INq(tabId, enterFrom, enterMethod, j8, i8, dotId, j9, bubbleId, bubbleType, j6, i9, foreignizationType, dotText, hpDotNum, dotType, i10, i7, j7, j10, i6, map5, map6, map4, str11, tabRouteConfig);
    }

    public C2386511INq(String tabId, String enterFrom, String enterMethod, long j, int i, String dotId, long j2, String bubbleId, String bubbleType, long j3, int i2, String foreignizationType, String dotText, String hpDotNum, String dotType, int i3, int i4, long j4, long j5, int i5, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, Map<String, String> map3, String str, TabRouteConfig tabRouteConfig) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(dotId, "dotId");
        Intrinsics.checkNotNullParameter(bubbleId, "bubbleId");
        Intrinsics.checkNotNullParameter(bubbleType, "bubbleType");
        Intrinsics.checkNotNullParameter(foreignizationType, "foreignizationType");
        Intrinsics.checkNotNullParameter(dotText, "dotText");
        Intrinsics.checkNotNullParameter(hpDotNum, "hpDotNum");
        Intrinsics.checkNotNullParameter(dotType, "dotType");
        this.LIZ = tabId;
        this.LIZIZ = enterFrom;
        this.LIZJ = enterMethod;
        this.LIZLLL = j;
        this.LJ = i;
        this.LJFF = dotId;
        this.LJI = j2;
        this.LJII = bubbleId;
        this.LJIIIIZZ = bubbleType;
        this.LJIIIZ = j3;
        this.LJIIJ = i2;
        this.LJIIJJI = foreignizationType;
        this.LJIIL = dotText;
        this.LJIILIIL = hpDotNum;
        this.LJIILJJIL = dotType;
        this.LJIILL = i3;
        this.LJIILLIIL = i4;
        this.LJIIZILJ = j4;
        this.LJIJ = j5;
        this.LJIJI = i5;
        this.LJIJJ = map;
        this.LJIJJLI = map2;
        this.LJIL = map3;
        this.LJJ = str;
        this.LJJI = tabRouteConfig;
    }
}
