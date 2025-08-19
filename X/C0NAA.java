package X;

import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NAA, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NAA {

    @SerializedName("mall_preload_timing")
    public final int LIZ;

    @SerializedName("allow_preload_page")
    public final List<String> LIZIZ;

    @SerializedName("allow_preload_gecko_min_version")
    public final String LIZJ;

    @SerializedName("create_lynx_view")
    public final C0NAC LIZLLL;

    @SerializedName("decode_template")
    public final C0NAB LJ;

    @SerializedName("load_template")
    public final C0NAC LJFF;

    @SerializedName("render_template")
    public final C0N3X LJI;

    @SerializedName("decode_components_template")
    public final C0N3Y LJII;

    @SerializedName("preload_lynx_env")
    public final int LJIIIIZZ;

    @SerializedName("check_lynx_env_interval")
    public final long LJIIIZ;

    @SerializedName("thread_max_num")
    public final int LJIIJ;

    @SerializedName("thread_core_num")
    public final int LJIIJJI;
    public Map<Integer, C0NAV> LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NAA)) {
            return false;
        }
        C0NAA c0naa = (C0NAA) obj;
        return this.LIZ == c0naa.LIZ && Intrinsics.areEqual(this.LIZIZ, c0naa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0naa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0naa.LIZLLL) && Intrinsics.areEqual(this.LJ, c0naa.LJ) && Intrinsics.areEqual(this.LJFF, c0naa.LJFF) && Intrinsics.areEqual(this.LJI, c0naa.LJI) && Intrinsics.areEqual(this.LJII, c0naa.LJII) && this.LJIIIIZZ == c0naa.LJIIIIZZ && this.LJIIIZ == c0naa.LJIIIZ && this.LJIIJ == c0naa.LJIIJ && this.LJIIJJI == c0naa.LJIIJJI;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        List<String> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C0NAC c0nac = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (c0nac == null ? 0 : c0nac.hashCode())) * 31;
        C0NAB c0nab = this.LJ;
        int iHashCode4 = (iHashCode3 + (c0nab == null ? 0 : c0nab.hashCode())) * 31;
        C0NAC c0nac2 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (c0nac2 == null ? 0 : c0nac2.hashCode())) * 31;
        C0N3X c0n3x = this.LJI;
        int iHashCode6 = (iHashCode5 + (c0n3x == null ? 0 : c0n3x.hashCode())) * 31;
        C0N3Y c0n3y = this.LJII;
        int iHashCode7 = (((iHashCode6 + (c0n3y != null ? c0n3y.hashCode() : 0)) * 31) + this.LJIIIIZZ) * 31;
        long j = this.LJIIIZ;
        return ((((iHashCode7 + ((int) (j ^ (j >>> 32)))) * 31) + this.LJIIJ) * 31) + this.LJIIJJI;
    }

    public final String toString() {
        return "MallPreloadConfig(preloadTiming=" + this.LIZ + ", allowPreloadPage=" + this.LIZIZ + ", allowPreloadGeckoMinVersion=" + this.LIZJ + ", preCreateLynxView=" + this.LIZLLL + ", preDecodeTemplate=" + this.LJ + ", preLoadTemplate=" + this.LJFF + ", preRenderTemplate=" + this.LJI + ", preDecodeComponent=" + this.LJII + ", preloadLynxEnv=" + this.LJIIIIZZ + ", checkLynxEnvInterval=" + this.LJIIIZ + ", maxThreadNum=" + this.LJIIJ + ", coreThreadNum=" + this.LJIIJJI + ')';
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LJIIIZ;
    }

    public final int LJ() {
        return this.LJIIJJI;
    }

    public final int LJFF() {
        return this.LJIIJ;
    }

    public final C0NAC LJI() {
        return this.LIZLLL;
    }

    public final C0N3Y LJII() {
        return this.LJII;
    }

    public final C0NAB LJIIIIZZ() {
        return this.LJ;
    }

    public final C0NAC LJIIIZ() {
        return this.LJFF;
    }

    public final C0N3X LJIIJ() {
        return this.LJI;
    }

    public final int LJIIJJI() {
        return this.LJIIIIZZ;
    }

    public final int LJIIL() {
        return this.LIZ;
    }

    public C0NAA() {
        this(0, null, null, null, null, null, null, null, 0, 5000L, 10, 5);
    }

    public final Set<Integer> LIZ() {
        Set<Integer> setLJI;
        Set<Integer> setLJI2;
        Set<Integer> setLJI3;
        Set<Integer> setLJI4;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C0NAC c0nac = this.LIZLLL;
        if (c0nac != null && (setLJI4 = c0nac.LJI()) != null) {
            linkedHashSet.addAll(setLJI4);
        }
        C0NAB c0nab = this.LJ;
        if (c0nab != null && (setLJI3 = c0nab.LJI()) != null) {
            linkedHashSet.addAll(setLJI3);
        }
        C0NAC c0nac2 = this.LJFF;
        if (c0nac2 != null && (setLJI2 = c0nac2.LJI()) != null) {
            linkedHashSet.addAll(setLJI2);
        }
        C0N3X c0n3x = this.LJI;
        if (c0n3x != null && (setLJI = c0n3x.LJI()) != null) {
            linkedHashSet.addAll(setLJI);
        }
        return linkedHashSet;
    }

    public C0NAA(int i, List<String> list, String str, C0NAC c0nac, C0NAB c0nab, C0NAC c0nac2, C0N3X c0n3x, C0N3Y c0n3y, int i2, long j, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = list;
        this.LIZJ = str;
        this.LIZLLL = c0nac;
        this.LJ = c0nab;
        this.LJFF = c0nac2;
        this.LJI = c0n3x;
        this.LJII = c0n3y;
        this.LJIIIIZZ = i2;
        this.LJIIIZ = j;
        this.LJIIJ = i3;
        this.LJIIJJI = i4;
    }
}
