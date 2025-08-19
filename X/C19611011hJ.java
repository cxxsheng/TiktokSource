package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.11hJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19611011hJ {

    @SerializedName("auto_intro_enabled")
    public boolean LIZ;

    @SerializedName("show_when_introducing_manually")
    public boolean LJIIIZ;

    @SerializedName("use_toolbar_data")
    public boolean LJIIJ;

    @SerializedName("can_intro_nonunion_game")
    public boolean LJIIJJI;

    @SerializedName("can_intro_book_game")
    public boolean LJIIL;

    @SerializedName("push_use_new_tag")
    public boolean LJIILL;

    @SerializedName("opt_strategy_fix")
    public boolean LJIJ;

    @SerializedName("opt_strategy_enter_delay")
    public boolean LJIJI;

    @SerializedName("opt_strategy_user_portrait")
    public boolean LJIJJ;

    @SerializedName("opt_strategy_keep_alive")
    public boolean LJIJJLI;

    @SerializedName("auto_intro_when_enter")
    public boolean LJJ;

    @SerializedName("show_auto_intro_tag")
    public boolean LJJI;

    @SerializedName("enter_room_delay_seconds")
    public int LIZIZ = 100;

    @SerializedName("enter_room_no_intro_delay_seconds")
    public int LIZJ = 10;

    @SerializedName("manual_intro_interval_seconds")
    public int LIZLLL = 5;

    @SerializedName("auto_intro_interval_seconds")
    public int LJ = 360;

    @SerializedName("auto_intro_max_times")
    public int LJFF = 100;

    @SerializedName("manual_override_show_delay_milliseconds")
    public int LJI = 300;

    @SerializedName("can_intro_downloaded_apps")
    public boolean LJII = true;

    @SerializedName("same_showing_priority")
    public boolean LJIIIIZZ = true;

    @SerializedName("report_threshold")
    public float LJIILIIL = 0.01f;

    @SerializedName("user_tag_features")
    public List<String> LJIILJJIL = new ArrayList();

    @SerializedName("business_key")
    public String LJIILLIIL = "client_intelligence";

    @SerializedName("predict_interval")
    public float LJIIZILJ = 5.0f;

    @SerializedName("opt_user_portrait_multi_game")
    public boolean LJIL = true;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LJIILLIIL;
    }

    public final boolean LJ() {
        return this.LJII;
    }

    public final int LJFF() {
        return this.LIZIZ;
    }

    public final int LJI() {
        return this.LIZJ;
    }

    public final int LJII() {
        return this.LIZLLL;
    }

    public final boolean LJIIIIZZ() {
        return this.LJIL;
    }

    public final boolean LJIIIZ() {
        return this.LJIJJLI;
    }

    public final boolean LJIIJ() {
        return this.LJIJI;
    }

    public final boolean LJIIJJI() {
        return this.LJIJ;
    }

    public final boolean LJIIL() {
        return this.LJIJJ;
    }

    public final float LJIILIIL() {
        return this.LJIIZILJ;
    }

    public final float LJIILJJIL() {
        return this.LJIILIIL;
    }

    public final boolean LJIILL() {
        return this.LJIIIIZZ;
    }

    public final boolean LJIILLIIL() {
        return this.LJIIIZ;
    }
}
