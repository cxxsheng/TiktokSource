package X;

import android.content.Context;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NAt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C593840NAt {
    public final Context LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final C592370N5c LJFF;
    public final int LJI;
    public final Integer LJII;
    public final Integer LJIIIIZZ;
    public final String LJIIIZ;
    public final List<String> LJIIJ;
    public final Map<String, Object> LJIIJJI;
    public final Map<String, Object> LJIIL;
    public final Map<String, Object> LJIILIIL;
    public final List<Object> LJIILJJIL;
    public final String LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C593840NAt)) {
            return false;
        }
        C593840NAt c593840NAt = (C593840NAt) obj;
        return Intrinsics.areEqual(this.LIZ, c593840NAt.LIZ) && this.LIZIZ == c593840NAt.LIZIZ && this.LIZJ == c593840NAt.LIZJ && this.LIZLLL == c593840NAt.LIZLLL && this.LJ == c593840NAt.LJ && Intrinsics.areEqual(this.LJFF, c593840NAt.LJFF) && this.LJI == c593840NAt.LJI && Intrinsics.areEqual(this.LJII, c593840NAt.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c593840NAt.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c593840NAt.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c593840NAt.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c593840NAt.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c593840NAt.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c593840NAt.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c593840NAt.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c593840NAt.LJIILL);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        C592370N5c c592370N5c = this.LJFF;
        int iHashCode2 = (((iHashCode + (c592370N5c == null ? 0 : c592370N5c.hashCode())) * 31) + this.LJI) * 31;
        Integer num = this.LJII;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJIIIIZZ;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.LJIIIZ;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.LJIIJ;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, Object> map = this.LJIIJJI;
        int iHashCode7 = (iHashCode6 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.LJIIL;
        int iHashCode8 = (iHashCode7 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, Object> map3 = this.LJIILIIL;
        int iHashCode9 = (iHashCode8 + (map3 == null ? 0 : map3.hashCode())) * 31;
        List<Object> list2 = this.LJIILJJIL;
        return ((iHashCode9 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.LJIILL.hashCode();
    }

    public final String toString() {
        return "AnnieXPreLoadParams(context=" + this.LIZ + ", enableJSRuntime=" + this.LIZIZ + ", enableLoopAsync=" + this.LIZJ + ", enableStrictMode=" + this.LIZLLL + ", enableSyncFlush=" + this.LJ + ", lynxCardGroupParams=" + this.LJFF + ", lynxThreadStrategy=" + this.LJI + ", presetHeightSpec=" + this.LJII + ", presetWidthSpec=" + this.LJIIIIZZ + ", initData=" + this.LJIIIZ + ", initDataStrings=" + this.LJIIJ + ", appendData=" + this.LJIIJJI + ", rootGlobalProps=" + this.LJIIL + ", ecGlobalProps=" + this.LJIILIIL + ", behaviors=" + this.LJIILJJIL + ", bid=" + this.LJIILL + ')';
    }

    public C593840NAt(Context context, boolean z, boolean z2, boolean z3, boolean z4, C592370N5c c592370N5c, int i, Integer num, Integer num2, String str, List<String> list, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, Map<String, ? extends Object> map3, List<Object> list2, String bid) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.LIZ = context;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = z4;
        this.LJFF = c592370N5c;
        this.LJI = i;
        this.LJII = num;
        this.LJIIIIZZ = num2;
        this.LJIIIZ = str;
        this.LJIIJ = list;
        this.LJIIJJI = map;
        this.LJIIL = map2;
        this.LJIILIIL = map3;
        this.LJIILJJIL = list2;
        this.LJIILL = bid;
    }
}
