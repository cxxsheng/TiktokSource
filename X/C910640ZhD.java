package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: X.0ZhD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C910640ZhD {

    @SerializedName("preload_type")
    public int LIZ;

    @SerializedName("enable_backup")
    public boolean LIZLLL;

    @SerializedName("enable_pre_create_surface")
    public boolean LJIIJ;

    @SerializedName("enable_pre_enter_room")
    public boolean LJIIJJI;

    @SerializedName("ab_params")
    public Map<String, ? extends Object> LJIILJJIL;

    @SerializedName("show_toast_enable")
    public boolean LJIILLIIL;

    @SerializedName("predict_interval")
    public long LIZIZ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    @SerializedName("preload_interval")
    public long LIZJ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    @SerializedName("duration")
    public long LJ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    @SerializedName("enable_bandwidth_limit")
    public boolean LJFF = true;

    @SerializedName("limit_start_time")
    public String LJI = "19:00";

    @SerializedName("limit_end_time")
    public String LJII = "23:59";

    @SerializedName("aweme_feed_feature")
    public ArrayList<String> LJIIIIZZ = new ArrayList<>();

    @SerializedName("room_count")
    public int LJIIIZ = 3;

    @SerializedName("enable_room_tags")
    public boolean LJIIL = true;

    @SerializedName("refresh_room_tag_interval")
    public int LJIILIIL = 7;

    @SerializedName("max_wait_duration")
    public long LJIILL = 2000;

    public final Map<String, Object> LIZ() {
        return this.LJIILJJIL;
    }

    public final long LIZIZ() {
        return this.LJ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LJFF;
    }

    public final boolean LJ() {
        return this.LJIIJ;
    }

    public final boolean LJFF() {
        return this.LJIIJJI;
    }

    public final boolean LJI() {
        return this.LJIIL;
    }

    public final ArrayList<String> LJII() {
        return this.LJIIIIZZ;
    }

    public final String LJIIIIZZ() {
        return this.LJII;
    }

    public final String LJIIIZ() {
        return this.LJI;
    }

    public final long LJIIJ() {
        return this.LJIILL;
    }

    public final long LJIIJJI() {
        return this.LIZIZ;
    }

    public final long LJIIL() {
        return this.LIZJ;
    }

    public final int LJIILIIL() {
        return this.LJIIIZ;
    }

    public final boolean LJIILJJIL() {
        return this.LJIILLIIL;
    }

    public final boolean LJIILL() {
        if (this.LIZ == 1) {
            return true;
        }
        return false;
    }

    public final boolean LJIILLIIL() {
        if (this.LIZ != 0) {
            return true;
        }
        return false;
    }

    public final boolean LJIIZILJ() {
        if (this.LIZ == 2) {
            return true;
        }
        return false;
    }
}
