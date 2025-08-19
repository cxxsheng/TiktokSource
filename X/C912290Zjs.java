package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0Zjs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C912290Zjs {

    @SerializedName("predict_enable")
    public boolean LIZ;

    @SerializedName("strategy_opt_enable")
    public boolean LIZJ;

    @SerializedName("strategy_opt_backup_enable")
    public boolean LIZLLL;

    @SerializedName("preload_interval")
    public long LJ;

    @SerializedName("all_room_preload_interval")
    public long LJFF;

    @SerializedName("preload_enable")
    public boolean LJI;

    @SerializedName("predict_enable_index_list")
    public List<Integer> LJII;

    @SerializedName("run_event_enable")
    public boolean LJIIIIZZ;

    @SerializedName("click_predict_enable")
    public boolean LJIIIZ;

    @SerializedName("click_refresh_enable")
    public boolean LJIIJ;

    @SerializedName("all_enter_name_enable")
    public boolean LJIIL;

    @SerializedName("show_toast_enable")
    public boolean LJIILIIL;

    @SerializedName("predict_interval")
    public long LIZIZ = PageSessionHandleDelay.DEFAULT;

    @SerializedName("register_message_handler_enable")
    public boolean LJIIJJI = true;

    @SerializedName("run_event_list")
    public ArrayList<String> LJIILJJIL = new ArrayList<>();

    public final boolean LIZ() {
        return this.LJIIL;
    }

    public final long LIZIZ() {
        return this.LJFF;
    }

    public final boolean LIZJ() {
        return this.LJIIIZ;
    }

    public final boolean LIZLLL() {
        return this.LJIIJ;
    }

    public final boolean LJ() {
        return this.LIZ;
    }

    public final List<Integer> LJFF() {
        return this.LJII;
    }

    public final long LJI() {
        return this.LIZIZ;
    }

    public final boolean LJII() {
        return this.LJI;
    }

    public final long LJIIIIZZ() {
        return this.LJ;
    }

    public final boolean LJIIIZ() {
        return this.LJIIJJI;
    }

    public final boolean LJIIJ() {
        return this.LJIIIIZZ;
    }

    public final boolean LJIIJJI() {
        return this.LJIILIIL;
    }

    public final boolean LJIIL() {
        return this.LIZLLL;
    }

    public final boolean LJIILIIL() {
        return this.LIZJ;
    }
}
