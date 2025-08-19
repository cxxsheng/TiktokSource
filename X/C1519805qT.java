package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;

/* renamed from: X.05qT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1519805qT {

    @SerializedName("return_square_immediately_time")
    public int LIZ;

    @SerializedName("return_square_dialog_time")
    public int LIZIZ;

    @SerializedName("scroll_count")
    public int LIZJ;

    @SerializedName("close_live_return_tab")
    public int LIZLLL;

    @SerializedName("close_live_return_tab_category")
    public String LJ;

    @SerializedName("to_square_remind_type")
    public int LJFF;

    @SerializedName("to_square_toast_content")
    public String LJI;

    @SerializedName("launch_enter_live_enable")
    public int LJII;

    @SerializedName("launch_tab")
    public int LJIIIIZZ;

    @SerializedName("launch_tab_category")
    public String LJIIIZ;

    @SerializedName("allow_back_square_enable")
    public int LJIIJ;

    public static int LIZLLL(int i) {
        if (i == 1) {
            return 192;
        }
        if (i == 2) {
            return 32;
        }
        if (i == 3) {
            return 64;
        }
        if (i != 4) {
            return -1;
        }
        return BalanceExecutionNormalLow.ID;
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LJI;
    }

    public final int LJI() {
        return this.LJFF;
    }
}
