package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0RhQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C706930RhQ {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("show_sticker_name")
    public final boolean LIZIZ;

    @SerializedName("show_more_text")
    public final boolean LIZJ;

    @SerializedName("support_cancel")
    public final boolean LIZLLL;

    @SerializedName("scroll_hide_tools")
    public final boolean LJ;

    @SerializedName("count")
    public final int LJFF;

    @SerializedName("shoot_same_auto_open")
    public final boolean LJI;

    @SerializedName("support_tap_open")
    public final boolean LJII;

    @SerializedName("optimize_cancel_icon")
    public final boolean LJIIIIZZ;

    @SerializedName("multi_sticker_optimize")
    public final boolean LJIIIZ;

    @SerializedName("hidden_favorite_effect")
    public final boolean LJIIJ;

    @SerializedName("support_upslide_open_panel")
    public final boolean LJIIJJI;

    @SerializedName("optimize_forbid_icon")
    public final boolean LJIIL;

    @SerializedName("support_left_gesture")
    public final boolean LJIILIIL;

    @SerializedName("support_exposure")
    public final boolean LJIILJJIL;

    @SerializedName("hidden_mask_when_exposed")
    public final boolean LJIILL;

    @SerializedName("prop_entrance_open_panel")
    public final boolean LJIILLIIL;

    @SerializedName("show_recent_use")
    public final boolean LJIIZILJ;

    @SerializedName("support_down_gesture")
    public final boolean LJIJ;

    @SerializedName("left_gesture_when_exposed")
    public final boolean LJIJI;

    @SerializedName("up_gesture_when_exposed")
    public final int LJIJJ;

    @SerializedName("support_right_exit")
    public final boolean LJIJJLI;

    @SerializedName("support_long_press")
    public final boolean LJIL;

    @SerializedName("list_cache_interval")
    public final long LJJ;

    @SerializedName("recent_use_count")
    public final int LJJI;

    @SerializedName("effect_my_limit_count")
    public final int LJJIFFI;

    public final Object[] LJIIIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Integer.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ), Boolean.valueOf(this.LJIIIZ), Boolean.valueOf(this.LJIIJ), Boolean.valueOf(this.LJIIJJI), Boolean.valueOf(this.LJIIL), Boolean.valueOf(this.LJIILIIL), Boolean.valueOf(this.LJIILJJIL), Boolean.valueOf(this.LJIILL), Boolean.valueOf(this.LJIILLIIL), Boolean.valueOf(this.LJIIZILJ), Boolean.valueOf(this.LJIJ), Boolean.valueOf(this.LJIJI), Integer.valueOf(this.LJIJJ), Boolean.valueOf(this.LJIJJLI), Boolean.valueOf(this.LJIL), Long.valueOf(this.LJJ), Integer.valueOf(this.LJJI), Integer.valueOf(this.LJJIFFI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C706930RhQ) {
            return CheckNpe.checkEqual(((C706930RhQ) obj).LJIIIZ(), LJIIIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SlideSlipBottomStickerConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIIIZ());
    }

    public final boolean LIZ() {
        return this.LJI;
    }

    public final int LIZIZ() {
        return this.LJFF;
    }

    public final int LIZJ() {
        return this.LJJIFFI;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final boolean LJ() {
        return this.LJIIJ;
    }

    public final boolean LJFF() {
        return this.LJIILL;
    }

    public final boolean LJI() {
        return this.LJIJI;
    }

    public final long LJII() {
        return this.LJJ;
    }

    public final boolean LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final boolean LJIIJ() {
        return this.LJIIIIZZ;
    }

    public final boolean LJIIJJI() {
        return this.LJIIL;
    }

    public final boolean LJIIL() {
        return this.LJIILLIIL;
    }

    public final int LJIILIIL() {
        return this.LJJI;
    }

    public final boolean LJIILJJIL() {
        return this.LJ;
    }

    public final boolean LJIILL() {
        return this.LJIIZILJ;
    }

    public final boolean LJIILLIIL() {
        return this.LIZIZ;
    }

    public final boolean LJIIZILJ() {
        return this.LIZLLL;
    }

    public final boolean LJIJ() {
        return this.LJIJ;
    }

    public final boolean LJIJI() {
        return this.LJIILIIL;
    }

    public final boolean LJIJJ() {
        return this.LJIL;
    }

    public final boolean LJIJJLI() {
        return this.LJIJJLI;
    }

    public final boolean LJIL() {
        return this.LJIIJJI;
    }

    public final boolean LJJ() {
        return this.LJII;
    }

    public final int LJJI() {
        return this.LJIJJ;
    }

    public C706930RhQ() {
        this(false, false, false, false, true, 30, false, false, false, true, false, false, true, false, false, false, false, false, false, false, 0, false, false, -1L, 10, -1);
    }

    public C706930RhQ(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, int i2, boolean z20, boolean z21, long j, int i3, int i4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = i;
        this.LJI = z6;
        this.LJII = z7;
        this.LJIIIIZZ = z8;
        this.LJIIIZ = z9;
        this.LJIIJ = z10;
        this.LJIIJJI = z11;
        this.LJIIL = z12;
        this.LJIILIIL = z13;
        this.LJIILJJIL = z14;
        this.LJIILL = z15;
        this.LJIILLIIL = z16;
        this.LJIIZILJ = z17;
        this.LJIJ = z18;
        this.LJIJI = z19;
        this.LJIJJ = i2;
        this.LJIJJLI = z20;
        this.LJIL = z21;
        this.LJJ = j;
        this.LJJI = i3;
        this.LJJIFFI = i4;
    }
}
