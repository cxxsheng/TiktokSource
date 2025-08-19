package X;

import com.bytedance.android.livesdk.config.LIVE_LINKMIC_DYNAMIC_CONFIG;
import com.bytedance.android.livesdk.config.LiveLinkmicDynamicConfig;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* renamed from: X.0Q3Z, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q3Z {

    @SerializedName("total_enable")
    public boolean LIZ;

    @SerializedName("view_post_opt")
    public boolean LIZIZ;

    @SerializedName("preview_rv_reuse")
    public boolean LIZJ;

    @SerializedName("preview_rv_leak_fix")
    public boolean LJ;

    @SerializedName("show_content_when_seat_draw_protect")
    public long LJI;

    @SerializedName("nita_save_map_opt")
    public boolean LJII;

    @SerializedName("inner_draw_wrds_preload")
    public boolean LJIIIIZZ;

    @SerializedName("log_opt")
    public boolean LJIIIZ;

    @SerializedName("preview_rv_disable_list")
    public List<String> LIZLLL = CollectionsKt__CollectionsJVMKt.listOf("24");

    @SerializedName("preview_rv_disable_classics_team_fight")
    public boolean LJFF = true;

    public final List<String> LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZLLL() {
        return this.LJI;
    }

    public final boolean LJII() {
        return this.LJIIIZ;
    }

    public final boolean LIZ() {
        if (this.LIZ && this.LJFF) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        if (this.LIZ && this.LJ) {
            return true;
        }
        return false;
    }

    public final boolean LJ() {
        if (this.LIZ && this.LJIIIIZZ) {
            return true;
        }
        return false;
    }

    public final boolean LJI() {
        if (this.LIZ && this.LIZIZ) {
            return true;
        }
        return false;
    }

    public final boolean LJFF() {
        List<String> listLIZ;
        if (!this.LIZ || !this.LIZJ) {
            return false;
        }
        LiveLinkmicDynamicConfig value = LIVE_LINKMIC_DYNAMIC_CONFIG.INSTANCE.getValue();
        if (value != null && (listLIZ = value.LIZ()) != null && !listLIZ.isEmpty()) {
            return false;
        }
        return true;
    }
}
