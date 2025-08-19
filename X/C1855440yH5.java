package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0yH5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855440yH5 {

    @SerializedName("cold_start_config_enable")
    public final boolean LIZ;

    @SerializedName("mango_incentive_card_enable")
    public final boolean LIZIZ;

    @SerializedName("mango_incentive_notice_enable")
    public final boolean LIZJ;

    @SerializedName("mango_incentive_route_enable")
    public final boolean LIZLLL;

    @SerializedName("mango_incentive_message_entrance_enable")
    public final boolean LJ;

    @SerializedName("mango_incentive_main_hall_do_action_enable")
    public final boolean LJFF;

    @SerializedName("mango_incentive_back_flow_enable")
    public final boolean LJI;

    @SerializedName("mango_invite_panel_opt_enable")
    public final boolean LJII;

    @SerializedName("mango_reward_tips_enable")
    public final boolean LJIIIIZZ;

    @SerializedName("force_in_mango_2025")
    public final boolean LJIIIZ;

    public final Object[] LJIIIIZZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ), Boolean.valueOf(this.LJIIIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1855440yH5) {
            return CheckNpe.checkEqual(((C1855440yH5) obj).LJIIIIZZ(), LJIIIIZZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIIIZZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMIncentiveMangoControlSettings$MangoConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIIIIZZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LJIIIZ;
    }

    public final boolean LIZJ() {
        return this.LJII;
    }

    public final boolean LIZLLL() {
        return this.LJI;
    }

    public final boolean LJ() {
        return this.LIZIZ;
    }

    public final boolean LJFF() {
        return this.LJFF;
    }

    public final boolean LJI() {
        return this.LIZJ;
    }

    public final boolean LJII() {
        return this.LIZLLL;
    }

    public final boolean LJIIIZ() {
        return this.LJIIIIZZ;
    }

    public C1855440yH5() {
        this(true, true, true, true, true, true, true, true, true, false);
    }

    public C1855440yH5(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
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
