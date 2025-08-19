package X;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UjA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784450UjA {
    public final List<String> LIZ;
    public final List<String> LIZIZ;
    public final List<String> LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final boolean LJFF;
    public final String LJI;
    public final String LJII;
    public final Map<String, Object> LJIIIIZZ;
    public final HashMap<String, String> LJIIIZ;
    public final Boolean LJIIJ;
    public final Boolean LJIIJJI;
    public final Function1<Integer, Unit> LJIIL;
    public final InterfaceC784420Uj7 LJIILIIL;
    public final Function2<Integer, String, Unit> LJIILJJIL;

    public C784450UjA() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C784450UjA)) {
            return false;
        }
        C784450UjA c784450UjA = (C784450UjA) obj;
        return Intrinsics.areEqual(this.LIZ, c784450UjA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c784450UjA.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c784450UjA.LIZJ) && this.LIZLLL == c784450UjA.LIZLLL && this.LJ == c784450UjA.LJ && this.LJFF == c784450UjA.LJFF && Intrinsics.areEqual(this.LJI, c784450UjA.LJI) && Intrinsics.areEqual(this.LJII, c784450UjA.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c784450UjA.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c784450UjA.LJIIIZ) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.LJIIJ, c784450UjA.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c784450UjA.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c784450UjA.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c784450UjA.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c784450UjA.LJIILJJIL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZJ;
        int iHashCode3 = (((((((iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        String str = this.LJI;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJII;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, Object> map = this.LJIIIIZZ;
        int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
        HashMap<String, String> map2 = this.LJIIIZ;
        int iHashCode7 = (iHashCode6 + (map2 == null ? 0 : map2.hashCode())) * 31 * 31;
        Boolean bool = this.LJIIJ;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJIIJJI;
        int iHashCode9 = (iHashCode8 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Function1<Integer, Unit> function1 = this.LJIIL;
        int iHashCode10 = (iHashCode9 + (function1 == null ? 0 : function1.hashCode())) * 31;
        InterfaceC784420Uj7 interfaceC784420Uj7 = this.LJIILIIL;
        int iHashCode11 = (iHashCode10 + (interfaceC784420Uj7 == null ? 0 : interfaceC784420Uj7.hashCode())) * 31;
        Function2<Integer, String, Unit> function2 = this.LJIILJJIL;
        return iHashCode11 + (function2 != null ? function2.hashCode() : 0);
    }

    public final String toString() {
        return "SearchGalleryParams(sourceImageList=" + this.LIZ + ", titleList=" + this.LIZIZ + ", schemaList=" + this.LIZJ + ", enableInfiniteLoop=" + this.LIZLLL + ", position=" + this.LJ + ", showBackButton=" + this.LJFF + ", btmId=" + this.LJI + ", btmPageId=" + this.LJII + ", logData=" + this.LJIIIIZZ + ", extraParams=" + this.LJIIIZ + ", longClickListener=null, useHighQuality=" + this.LJIIJ + ", enableShield=" + this.LJIIJJI + ", onPageSelected=" + this.LJIIL + ", dialogLifecycleCallback=" + this.LJIILIIL + ", onClickSchema=" + this.LJIILJJIL + ')';
    }

    public C784450UjA(List sourceImageList, List list, List list2, boolean z, int i, boolean z2, String str, String str2, Map map, Boolean bool, Boolean bool2, int i2) {
        HashMap<String, String> map2;
        list = (i2 & 2) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list;
        list2 = (i2 & 4) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list2;
        z = (i2 & 8) != 0 ? false : z;
        i = (i2 & 16) != 0 ? 0 : i;
        z2 = (i2 & 32) != 0 ? false : z2;
        str = (i2 & 64) != 0 ? null : str;
        str2 = (i2 & 128) != 0 ? null : str2;
        map = (i2 & 256) != 0 ? null : map;
        if ((i2 & 512) != 0) {
            map2 = new HashMap<>();
        } else {
            map2 = null;
        }
        bool = (i2 & 2048) != 0 ? Boolean.FALSE : bool;
        bool2 = (i2 & 4096) != 0 ? Boolean.FALSE : bool2;
        Intrinsics.checkNotNullParameter(sourceImageList, "sourceImageList");
        this.LIZ = sourceImageList;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = z;
        this.LJ = i;
        this.LJFF = z2;
        this.LJI = str;
        this.LJII = str2;
        this.LJIIIIZZ = map;
        this.LJIIIZ = map2;
        this.LJIIJ = bool;
        this.LJIIJJI = bool2;
        this.LJIIL = null;
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
    }
}
