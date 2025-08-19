package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1IXm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2389071IXm {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("enable_move_up_video")
    public boolean LIZIZ;

    @SerializedName("large_card_enter_anim_opt")
    public boolean LIZJ;

    @SerializedName("large_card_exit_anim_opt")
    public boolean LIZLLL;

    @SerializedName("c2_feed_anim_opt")
    public boolean LJ;

    @SerializedName("small_card_scale_cover")
    public boolean LJFF;

    @SerializedName("enable_nav_bar_opt")
    public boolean LJI;

    @SerializedName("enable_click_scroll_opt")
    public boolean LJII;

    @SerializedName("enable_cover_transition")
    public boolean LJIIIIZZ;

    @SerializedName("enable_round_rect")
    public boolean LJIIIZ;

    public final Object[] LJIIIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ), Boolean.valueOf(this.LJIIIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2389071IXm) {
            return CheckNpe.checkEqual(((C2389071IXm) obj).LJIIIZ(), LJIIIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MLChannelNewRouteExp$Config:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIIIZ());
    }

    public final boolean LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LJII;
    }

    public final boolean LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final boolean LJ() {
        return this.LIZIZ;
    }

    public final boolean LJFF() {
        return this.LJI;
    }

    public final boolean LJI() {
        return this.LJIIIZ;
    }

    public final boolean LJII() {
        return this.LIZJ;
    }

    public final boolean LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final boolean LJIIJ() {
        return this.LJFF;
    }

    public C2389071IXm() {
        this(true, true, false, false, false, false, false, false, false, false);
    }

    public C2389071IXm(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
        this.LJI = z7;
        this.LJII = z8;
        this.LJIIIIZZ = z9;
        this.LJIIIZ = z10;
    }
}
