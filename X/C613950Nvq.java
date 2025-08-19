package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nvq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C613950Nvq {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Boolean LJI;
    public final Boolean LJII;
    public final String LJIIIIZZ;
    public final Map<String, C613990Nvu> LJIIIZ;
    public final boolean LJIIJ;
    public final String LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C613950Nvq)) {
            return false;
        }
        C613950Nvq c613950Nvq = (C613950Nvq) obj;
        return Intrinsics.areEqual(this.LIZ, c613950Nvq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c613950Nvq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c613950Nvq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c613950Nvq.LIZLLL) && Intrinsics.areEqual(this.LJ, c613950Nvq.LJ) && Intrinsics.areEqual(this.LJFF, c613950Nvq.LJFF) && Intrinsics.areEqual(this.LJI, c613950Nvq.LJI) && Intrinsics.areEqual(this.LJII, c613950Nvq.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c613950Nvq.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c613950Nvq.LJIIIZ) && this.LJIIJ == c613950Nvq.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c613950Nvq.LJIIJJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool = this.LJI;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJII;
        int iHashCode8 = (iHashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str7 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Map<String, C613990Nvu> map = this.LJIIIZ;
        int iHashCode10 = (((iHashCode9 + (map == null ? 0 : map.hashCode())) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31;
        String str8 = this.LJIIJJI;
        return iHashCode10 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        return "NativePrefetchSettingConfig(path=" + this.LIZ + ", channel=" + this.LIZIZ + ", bundle=" + this.LIZJ + ", prefetchAB=" + this.LIZLLL + ", abKey=" + this.LJ + ", handleThreadKey=" + this.LJFF + ", handleOnIOThread=" + this.LJI + ", useForest=" + this.LJII + ", useConfigTag=" + this.LJIIIIZZ + ", geckoConfigs=" + this.LJIIIZ + ", allowPopup=" + this.LJIIJ + ", setting=" + this.LJIIJJI + ')';
    }

    public C613950Nvq() {
        this(null, null, null, null, null, null, Boolean.FALSE, Boolean.TRUE, null, null, false, null);
    }

    public C613950Nvq(String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, Boolean bool2, String str7, Map<String, C613990Nvu> map, boolean z, String str8) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = bool;
        this.LJII = bool2;
        this.LJIIIIZZ = str7;
        this.LJIIIZ = map;
        this.LJIIJ = z;
        this.LJIIJJI = str8;
    }
}
