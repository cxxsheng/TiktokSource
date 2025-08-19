package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XPC, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XPC {

    @SerializedName("theme_mode")
    public final int LIZ;

    @SerializedName("modules")
    public final List<C849850XFk> LIZIZ;

    @SerializedName("bottom_modules")
    public final List<C849850XFk> LIZJ;

    @SerializedName("entry_bubble_config")
    public final C0XQL LIZLLL;

    @SerializedName("entry_lottie_config")
    public final C0XQ8 LJ;

    @SerializedName("entry_lottie_config_list")
    public final List<C0XQ8> LJFF;

    @SerializedName("entry_caption_bubble_config")
    public final C0XQE LJI;

    @SerializedName("data_hash")
    public final String LJII;

    @SerializedName("hot_switch_type")
    public final int LJIIIIZZ;

    @SerializedName("support_appear_tabs")
    public final List<String> LJIIIZ;

    @SerializedName("sidebar_config")
    public final C01MH LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XPC)) {
            return false;
        }
        C0XPC c0xpc = (C0XPC) obj;
        return this.LIZ == c0xpc.LIZ && Intrinsics.areEqual(this.LIZIZ, c0xpc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0xpc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0xpc.LIZLLL) && Intrinsics.areEqual(this.LJ, c0xpc.LJ) && Intrinsics.areEqual(this.LJFF, c0xpc.LJFF) && Intrinsics.areEqual(this.LJI, c0xpc.LJI) && Intrinsics.areEqual(this.LJII, c0xpc.LJII) && this.LJIIIIZZ == c0xpc.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c0xpc.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c0xpc.LJIIJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        List<C849850XFk> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<C849850XFk> list2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        C0XQL c0xql = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (c0xql == null ? 0 : c0xql.hashCode())) * 31;
        C0XQ8 c0xq8 = this.LJ;
        int iHashCode4 = (iHashCode3 + (c0xq8 == null ? 0 : c0xq8.hashCode())) * 31;
        List<C0XQ8> list3 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        C0XQE c0xqe = this.LJI;
        int iHashCode6 = (iHashCode5 + (c0xqe == null ? 0 : c0xqe.hashCode())) * 31;
        String str = this.LJII;
        int iHashCode7 = (((iHashCode6 + (str == null ? 0 : str.hashCode())) * 31) + this.LJIIIIZZ) * 31;
        List<String> list4 = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (list4 == null ? 0 : list4.hashCode())) * 31;
        C01MH c01mh = this.LJIIJ;
        return iHashCode8 + (c01mh != null ? c01mh.hashCode() : 0);
    }

    public final String toString() {
        return "HomeSideBarBean(themeMode=" + this.LIZ + ", modules=" + this.LIZIZ + ", bottomModules=" + this.LIZJ + ", entryBubbleConfig=" + this.LIZLLL + ", entryLottieConfig=" + this.LJ + ", entryLottieConfigList=" + this.LJFF + ", entryCaptionBubbleConfig=" + this.LJI + ", dataHash=" + this.LJII + ", hotSwitchType=" + this.LJIIIIZZ + ", supportAppearTabs=" + this.LJIIIZ + ", sideBarConfig=" + this.LJIIJ + ')';
    }

    public final List<C849850XFk> LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LJII;
    }

    public final C0XQL LIZJ() {
        return this.LIZLLL;
    }

    public final C0XQE LIZLLL() {
        return this.LJI;
    }

    public final C0XQ8 LJ() {
        return this.LJ;
    }

    public final List<C0XQ8> LJFF() {
        return this.LJFF;
    }

    public final List<C849850XFk> LJI() {
        return this.LIZIZ;
    }

    public final List<String> LJII() {
        return this.LJIIIZ;
    }

    public final int LJIIIIZZ() {
        return this.LIZ;
    }

    public C0XPC() {
        this(0, null, null, null, null, null, null, null, 0, null, null);
    }

    public C0XPC(int i, List<C849850XFk> list, List<C849850XFk> list2, C0XQL c0xql, C0XQ8 c0xq8, List<C0XQ8> list3, C0XQE c0xqe, String str, int i2, List<String> list4, C01MH c01mh) {
        this.LIZ = i;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = c0xql;
        this.LJ = c0xq8;
        this.LJFF = list3;
        this.LJI = c0xqe;
        this.LJII = str;
        this.LJIIIIZZ = i2;
        this.LJIIIZ = list4;
        this.LJIIJ = c01mh;
    }
}
