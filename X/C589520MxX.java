package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MxX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C589520MxX {

    @SerializedName("lynx_schema")
    public final String LIZ;

    @SerializedName("item_type")
    public final Integer LIZIZ;

    @SerializedName("status")
    public final Integer LIZJ;

    @SerializedName("error_code")
    public final Integer LIZLLL;

    @SerializedName("error_msg")
    public final String LJ;

    @SerializedName("lynx_t_render_start")
    public final Long LJFF;

    @SerializedName("lynx_t_render_end")
    public final Long LJI;

    @SerializedName("is_preload")
    public final Integer LJII;

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LJIIIIZZ;

    @SerializedName("perf_dict")
    public final Map<String, Object> LJIIIZ;

    @SerializedName("setup_timing")
    public final Map<String, Object> LJIIJ;

    @SerializedName("pre_decode")
    public final Integer LJIIJJI;

    @SerializedName("create_kit_view_end")
    public final Long LJIIL;

    @SerializedName("trans_data_start")
    public final Long LJIILIIL;

    @SerializedName("trans_data_end")
    public final Long LJIILJJIL;

    @SerializedName("lynx_render_load_start")
    public final Long LJIILL;

    @SerializedName("lynx_card_load_start")
    public final Long LJIILLIIL;

    @SerializedName("t_update_start")
    public final Long LJIIZILJ;

    @SerializedName("t_load_resource")
    public final Long LJIJ;

    @SerializedName("t_read_template")
    public final Long LJIJI;

    @SerializedName("bind_type")
    public final Integer LJIJJ;

    @SerializedName("is_first_screen_ready")
    public final int LJIJJLI;
    public final boolean LJIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C589520MxX)) {
            return false;
        }
        C589520MxX c589520MxX = (C589520MxX) obj;
        return Intrinsics.areEqual(this.LIZ, c589520MxX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c589520MxX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c589520MxX.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c589520MxX.LIZLLL) && Intrinsics.areEqual(this.LJ, c589520MxX.LJ) && Intrinsics.areEqual(this.LJFF, c589520MxX.LJFF) && Intrinsics.areEqual(this.LJI, c589520MxX.LJI) && Intrinsics.areEqual(this.LJII, c589520MxX.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c589520MxX.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c589520MxX.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c589520MxX.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c589520MxX.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c589520MxX.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c589520MxX.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c589520MxX.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c589520MxX.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c589520MxX.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c589520MxX.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c589520MxX.LJIJ) && Intrinsics.areEqual(this.LJIJI, c589520MxX.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c589520MxX.LJIJJ) && this.LJIJJLI == c589520MxX.LJIJJLI && this.LJIL == c589520MxX.LJIL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.LJFF;
        int iHashCode6 = (iHashCode5 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num4 = this.LJII;
        int iHashCode8 = (iHashCode7 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str3 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, Object> map = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Integer num5 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Long l3 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.LJIILL;
        int iHashCode16 = (iHashCode15 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Long l7 = this.LJIILLIIL;
        int iHashCode17 = (iHashCode16 + (l7 == null ? 0 : l7.hashCode())) * 31;
        Long l8 = this.LJIIZILJ;
        int iHashCode18 = (iHashCode17 + (l8 == null ? 0 : l8.hashCode())) * 31;
        Long l9 = this.LJIJ;
        int iHashCode19 = (iHashCode18 + (l9 == null ? 0 : l9.hashCode())) * 31;
        Long l10 = this.LJIJI;
        int iHashCode20 = (iHashCode19 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Integer num6 = this.LJIJJ;
        return ((((iHashCode20 + (num6 != null ? num6.hashCode() : 0)) * 31) + this.LJIJJLI) * 31) + (this.LJIL ? 1231 : 1237);
    }

    public final String toString() {
        return "LynxCardMonitorBean(schema=" + this.LIZ + ", itemType=" + this.LIZIZ + ", status=" + this.LIZJ + ", errCode=" + this.LIZLLL + ", errMsg=" + this.LJ + ", renderStart=" + this.LJFF + ", renderEnd=" + this.LJI + ", isPreload=" + this.LJII + ", scene=" + this.LJIIIIZZ + ", prefDict=" + this.LJIIIZ + ", setupTiming=" + this.LJIIJ + ", pre_decode=" + this.LJIIJJI + ", createKitViewEnd=" + this.LJIIL + ", transDataStart=" + this.LJIILIIL + ", transDataEnd=" + this.LJIILJJIL + ", lynxRenderLoadStart=" + this.LJIILL + ", lynxCardLoadStart=" + this.LJIILLIIL + ", updateStart=" + this.LJIIZILJ + ", loadResource=" + this.LJIJ + ", readTemplate=" + this.LJIJI + ", bindType=" + this.LJIJJ + ", isFirstScreenReady=" + this.LJIJJLI + ", _reported=" + this.LJIL + ')';
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public final Integer LIZLLL() {
        return this.LJIIJJI;
    }

    public final Map<String, Object> LJ() {
        return this.LJIIIZ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final Map<String, Object> LJI() {
        return this.LJIIJ;
    }

    public C589520MxX() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, false);
    }

    public C589520MxX(String str, Integer num, Integer num2, Integer num3, String str2, Long l, Long l2, Integer num4, String str3, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, Integer num5, Long l3, Long l4, Long l5, Long l6, Long l7, Long l8, Long l9, Long l10, Integer num6, int i, boolean z) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = num3;
        this.LJ = str2;
        this.LJFF = l;
        this.LJI = l2;
        this.LJII = num4;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = map;
        this.LJIIJ = map2;
        this.LJIIJJI = num5;
        this.LJIIL = l3;
        this.LJIILIIL = l4;
        this.LJIILJJIL = l5;
        this.LJIILL = l6;
        this.LJIILLIIL = l7;
        this.LJIIZILJ = l8;
        this.LJIJ = l9;
        this.LJIJI = l10;
        this.LJIJJ = num6;
        this.LJIJJLI = i;
        this.LJIL = z;
    }

    public static C589520MxX LIZ(C589520MxX c589520MxX, String str, Integer num, Integer num2, Integer num3, String str2, Long l, Long l2, Integer num4, Map map, Map map2, Integer num5, Long l3, Long l4, Long l5, Long l6, Long l7, Long l8, Long l9, Long l10, Integer num6, int i, boolean z, int i2) {
        String str3;
        boolean z2 = z;
        Long l11 = l9;
        int i3 = i;
        Long l12 = l8;
        Long l13 = l7;
        Integer num7 = num5;
        Long l14 = l6;
        Long l15 = l3;
        Map map3 = map2;
        Integer num8 = num6;
        Map map4 = map;
        Long l16 = l2;
        Long l17 = l5;
        Integer num9 = num4;
        Long l18 = l;
        Long l19 = l10;
        Integer num10 = num3;
        Long l20 = l4;
        String str4 = str2;
        Integer num11 = num2;
        Integer num12 = num;
        String str5 = str;
        if ((i2 & 1) != 0) {
            str5 = c589520MxX.LIZ;
        }
        if ((i2 & 2) != 0) {
            num12 = c589520MxX.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            num11 = c589520MxX.LIZJ;
        }
        if ((i2 & 8) != 0) {
            num10 = c589520MxX.LIZLLL;
        }
        if ((i2 & 16) != 0) {
            str4 = c589520MxX.LJ;
        }
        if ((i2 & 32) != 0) {
            l18 = c589520MxX.LJFF;
        }
        if ((i2 & 64) != 0) {
            l16 = c589520MxX.LJI;
        }
        if ((i2 & 128) != 0) {
            num9 = c589520MxX.LJII;
        }
        if ((i2 & 256) != 0) {
            str3 = c589520MxX.LJIIIIZZ;
        } else {
            str3 = null;
        }
        if ((i2 & 512) != 0) {
            map4 = c589520MxX.LJIIIZ;
        }
        if ((i2 & 1024) != 0) {
            map3 = c589520MxX.LJIIJ;
        }
        if ((i2 & 2048) != 0) {
            num7 = c589520MxX.LJIIJJI;
        }
        if ((i2 & 4096) != 0) {
            l15 = c589520MxX.LJIIL;
        }
        if ((i2 & 8192) != 0) {
            l20 = c589520MxX.LJIILIIL;
        }
        if ((i2 & 16384) != 0) {
            l17 = c589520MxX.LJIILJJIL;
        }
        if ((32768 & i2) != 0) {
            l14 = c589520MxX.LJIILL;
        }
        if ((65536 & i2) != 0) {
            l13 = c589520MxX.LJIILLIIL;
        }
        if ((131072 & i2) != 0) {
            l12 = c589520MxX.LJIIZILJ;
        }
        if ((262144 & i2) != 0) {
            l11 = c589520MxX.LJIJ;
        }
        if ((524288 & i2) != 0) {
            l19 = c589520MxX.LJIJI;
        }
        if ((1048576 & i2) != 0) {
            num8 = c589520MxX.LJIJJ;
        }
        if ((2097152 & i2) != 0) {
            i3 = c589520MxX.LJIJJLI;
        }
        if ((i2 & 4194304) != 0) {
            z2 = c589520MxX.LJIL;
        }
        c589520MxX.getClass();
        int i4 = i3;
        boolean z3 = z2;
        String str6 = str4;
        Integer num13 = num7;
        Long l21 = l15;
        return new C589520MxX(str5, num12, num11, num10, str6, l18, l16, num9, str3, map4, map3, num13, l21, l20, l17, l14, l13, l12, l11, l19, num8, i4, z3);
    }
}
