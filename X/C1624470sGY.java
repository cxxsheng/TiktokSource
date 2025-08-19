package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0sGY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1624470sGY {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("bottom_right_card_enable")
    public boolean LIZIZ;

    @SerializedName("is_condition_enable")
    public boolean LIZJ = true;

    @SerializedName("is_enter_condition_enable")
    public boolean LIZLLL = true;

    @SerializedName("is_force_close_enable")
    public boolean LJ = true;

    @SerializedName("dsl_opt_enable")
    public boolean LJFF = true;

    @SerializedName("card_constraint_opt")
    public boolean LJI = true;

    @SerializedName("card_map_opt_enable")
    public boolean LJII = true;

    @SerializedName("card_lifecycle_callback_opt")
    public boolean LJIIIIZZ = true;

    @SerializedName("dsl_view_recycle_enable")
    public boolean LJIIIZ = true;

    @SerializedName("experimental_cards")
    public Map<String, Boolean> LJIIJ = MapsKt__MapsKt.hashMapOf(TuplesKt.to("10", Boolean.FALSE));

    @SerializedName("card_container_opt")
    public boolean LJIIJJI = true;

    @SerializedName("default_top_right_card_right_margin")
    public Integer LJIIL = 12;

    public final boolean LIZ() {
        return this.LJI;
    }

    public final boolean LIZIZ() {
        return this.LJIIJJI;
    }

    public final boolean LIZJ() {
        return this.LJIIIIZZ;
    }

    public final boolean LIZLLL() {
        return this.LJII;
    }

    public final Integer LJ() {
        return this.LJIIL;
    }

    public final boolean LJFF() {
        return this.LJFF;
    }

    public final boolean LJI() {
        return this.LJIIIZ;
    }

    public final boolean LJII() {
        return this.LIZ;
    }

    public final Map<String, Boolean> LJIIIIZZ() {
        return this.LJIIJ;
    }

    public final boolean LJIIIZ() {
        return this.LIZJ;
    }

    public final boolean LJIIJ() {
        return this.LIZLLL;
    }

    public final void LJIIJJI(Map<String, Boolean> map) {
        this.LJIIJ = map;
    }
}
