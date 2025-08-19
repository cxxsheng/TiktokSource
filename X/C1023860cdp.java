package X;

import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cdp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023860cdp {
    public final int LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public final List<FamiliarFeed> LIZLLL;
    public final Set<String> LJ;
    public final String LJFF;
    public final String LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final Set<String> LJIIIZ;
    public final int LJIIJ;
    public final String LJIIJJI;
    public final Boolean LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final Integer LJIILL;
    public final Map<String, String> LJIILLIIL;
    public final boolean LJIIZILJ;
    public final Map<String, String> LJIJ;
    public final Map<String, String> LJIJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1023860cdp)) {
            return false;
        }
        C1023860cdp c1023860cdp = (C1023860cdp) obj;
        return this.LIZ == c1023860cdp.LIZ && this.LIZIZ == c1023860cdp.LIZIZ && this.LIZJ == c1023860cdp.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1023860cdp.LIZLLL) && Intrinsics.areEqual(this.LJ, c1023860cdp.LJ) && Intrinsics.areEqual(this.LJFF, c1023860cdp.LJFF) && Intrinsics.areEqual(this.LJI, c1023860cdp.LJI) && this.LJII == c1023860cdp.LJII && this.LJIIIIZZ == c1023860cdp.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1023860cdp.LJIIIZ) && this.LJIIJ == c1023860cdp.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c1023860cdp.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1023860cdp.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1023860cdp.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1023860cdp.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1023860cdp.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1023860cdp.LJIILLIIL) && this.LJIIZILJ == c1023860cdp.LJIIZILJ && Intrinsics.areEqual(this.LJIJ, c1023860cdp.LJIJ) && Intrinsics.areEqual(this.LJIJI, c1023860cdp.LJIJI);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (((i + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ) * 31;
        List<FamiliarFeed> list = this.LIZLLL;
        int iHashCode = (i2 + (list == null ? 0 : list.hashCode())) * 31;
        Set<String> set = this.LJ;
        int iHashCode2 = (iHashCode + (set == null ? 0 : set.hashCode())) * 31;
        String str = this.LJFF;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJI;
        int iHashCode4 = (((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31;
        Set<String> set2 = this.LJIIIZ;
        int iHashCode5 = (((iHashCode4 + (set2 == null ? 0 : set2.hashCode())) * 31) + this.LJIIJ) * 31;
        String str3 = this.LJIIJJI;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.LJIIL;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.LJIILIIL;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIILJJIL;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.LJIILL;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        Map<String, String> map = this.LJIILLIIL;
        int iHashCode11 = (((iHashCode10 + (map == null ? 0 : map.hashCode())) * 31) + (this.LJIIZILJ ? 1231 : 1237)) * 31;
        Map<String, String> map2 = this.LJIJ;
        int iHashCode12 = (iHashCode11 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, String> map3 = this.LJIJI;
        return iHashCode12 + (map3 != null ? map3.hashCode() : 0);
    }

    public final String toString() {
        return "FamiliarFeedParam(pullType=" + this.LIZ + ", cursor=" + this.LIZIZ + ", level=" + this.LIZJ + ", currentItems=" + this.LIZLLL + ", duplicatedAwemeIds=" + this.LJ + ", awemeIds=" + this.LJFF + ", pushParams=" + this.LJI + ", recommendUserCursor=" + this.LJII + ", autoPullCount=" + this.LJIIIIZZ + ", yellowPointGids=" + this.LJIIIZ + ", yellowPointCount=" + this.LJIIJ + ", preloadAids=" + this.LJIIJJI + ", pushDislikeBarParam=" + this.LJIIL + ", scene=" + this.LJIILIIL + ", familiarCountContext=" + this.LJIILJJIL + ", storyStyle=" + this.LJIILL + ", cardBizLocation=" + this.LJIILLIIL + ", isPreload=" + this.LJIIZILJ + ", bizParamsMap=" + this.LJIJ + ", schemaParamMap=" + this.LJIJI + ')';
    }

    public static C1023860cdp LIZ(C1023860cdp c1023860cdp, int i, long j, int i2, Set set, int i3, int i4, Set set2, int i5, String str, Integer num, Map map, Map map2, int i6) {
        List<FamiliarFeed> list;
        String str2;
        String str3;
        String str4;
        Boolean bool;
        String str5;
        boolean z;
        Set set3 = set2;
        Map map3 = map;
        String str6 = str;
        long j2 = j;
        Integer num2 = num;
        int i7 = i4;
        int i8 = i3;
        int i9 = i2;
        Map map4 = map2;
        Set set4 = set;
        int i10 = i5;
        int i11 = i;
        if ((i6 & 1) != 0) {
            i11 = c1023860cdp.LIZ;
        }
        if ((i6 & 2) != 0) {
            j2 = c1023860cdp.LIZIZ;
        }
        if ((i6 & 4) != 0) {
            i9 = c1023860cdp.LIZJ;
        }
        Map<String, String> map5 = null;
        if ((i6 & 8) != 0) {
            list = c1023860cdp.LIZLLL;
        } else {
            list = null;
        }
        if ((i6 & 16) != 0) {
            set4 = c1023860cdp.LJ;
        }
        if ((i6 & 32) != 0) {
            str2 = c1023860cdp.LJFF;
        } else {
            str2 = null;
        }
        if ((i6 & 64) != 0) {
            str3 = c1023860cdp.LJI;
        } else {
            str3 = null;
        }
        if ((i6 & 128) != 0) {
            i8 = c1023860cdp.LJII;
        }
        if ((i6 & 256) != 0) {
            i7 = c1023860cdp.LJIIIIZZ;
        }
        if ((i6 & 512) != 0) {
            set3 = c1023860cdp.LJIIIZ;
        }
        if ((i6 & 1024) != 0) {
            i10 = c1023860cdp.LJIIJ;
        }
        if ((i6 & 2048) != 0) {
            str4 = c1023860cdp.LJIIJJI;
        } else {
            str4 = null;
        }
        if ((i6 & 4096) != 0) {
            bool = c1023860cdp.LJIIL;
        } else {
            bool = null;
        }
        if ((i6 & 8192) != 0) {
            str5 = c1023860cdp.LJIILIIL;
        } else {
            str5 = null;
        }
        if ((i6 & 16384) != 0) {
            str6 = c1023860cdp.LJIILJJIL;
        }
        if ((32768 & i6) != 0) {
            num2 = c1023860cdp.LJIILL;
        }
        if ((65536 & i6) != 0) {
            map3 = c1023860cdp.LJIILLIIL;
        }
        if ((131072 & i6) != 0) {
            z = c1023860cdp.LJIIZILJ;
        } else {
            z = false;
        }
        if ((262144 & i6) != 0) {
            map4 = c1023860cdp.LJIJ;
        }
        if ((i6 & 524288) != 0) {
            map5 = c1023860cdp.LJIJI;
        }
        c1023860cdp.getClass();
        return new C1023860cdp(i11, j2, i9, list, set4, str2, str3, i8, i7, set3, i10, str4, bool, str5, str6, num2, map3, z, map4, map5);
    }

    public /* synthetic */ C1023860cdp(int i, long j, int i2, List list, String str, String str2, int i3, Set set, int i4, String str3, Boolean bool, String str4, boolean z, Map map, Map map2, int i5) {
        this(i, (i5 & 2) != 0 ? 0L : j, (i5 & 4) != 0 ? 1 : i2, (i5 & 8) != 0 ? null : list, null, (i5 & 32) != 0 ? null : str, (i5 & 64) != 0 ? null : str2, 0, (i5 & 256) != 0 ? 0 : i3, (i5 & 512) != 0 ? null : set, (i5 & 1024) != 0 ? 0 : i4, (i5 & 2048) != 0 ? null : str3, (i5 & 4096) != 0 ? null : bool, (i5 & 8192) != 0 ? null : str4, null, null, null, (131072 & i5) != 0 ? false : z, (262144 & i5) != 0 ? null : map, (i5 & 524288) != 0 ? null : map2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1023860cdp(int i, long j, int i2, List<? extends FamiliarFeed> list, Set<String> set, String str, String str2, int i3, int i4, Set<String> set2, int i5, String str3, Boolean bool, String str4, String str5, Integer num, Map<String, String> map, boolean z, Map<String, String> map2, Map<String, String> map3) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = i2;
        this.LIZLLL = list;
        this.LJ = set;
        this.LJFF = str;
        this.LJI = str2;
        this.LJII = i3;
        this.LJIIIIZZ = i4;
        this.LJIIIZ = set2;
        this.LJIIJ = i5;
        this.LJIIJJI = str3;
        this.LJIIL = bool;
        this.LJIILIIL = str4;
        this.LJIILJJIL = str5;
        this.LJIILL = num;
        this.LJIILLIIL = map;
        this.LJIIZILJ = z;
        this.LJIJ = map2;
        this.LJIJI = map3;
    }
}
