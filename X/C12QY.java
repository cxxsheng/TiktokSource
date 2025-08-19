package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.12QY, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12QY {

    @SerializedName("sc_request_permission")
    public final boolean LJII;

    @SerializedName("enable_unity_log")
    public final boolean LIZ = true;

    @SerializedName("enable_unity_log_agent")
    public final boolean LIZIZ = true;

    @SerializedName("min_world_android_version")
    public final int LIZJ = 24;

    @SerializedName("enable_block_old_android")
    public final boolean LIZLLL = true;

    @SerializedName("add_game_view_early")
    public final boolean LJ = true;

    @SerializedName("enable_menu_recover")
    public final boolean LJFF = true;

    @SerializedName("npth_signal_recover")
    public final boolean LJI = true;

    @SerializedName("support_orientation_core_list")
    public final List<String> LJIIIIZZ = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("orientation_check_timeout")
    public final long LJIIIZ = 2000;

    public final boolean LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LJFF;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public final boolean LJ() {
        return this.LJI;
    }

    public final boolean LJFF() {
        return this.LJII;
    }

    public final List<String> LJI() {
        return this.LJIIIIZZ;
    }
}
