package X;

import com.bytedance.android.ad.sdk.utils.JsonToStringAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.18wC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21486918wC {

    @SerializedName("show_close")
    public final int LIZ;

    @SerializedName("show_close_seconds")
    public final int LIZIZ;

    @SerializedName("mute_type")
    public final int LIZJ;

    @SerializedName("show_mask")
    public final int LIZLLL;

    @SerializedName("inspire_type")
    public final int LJ;

    @SerializedName("quit_text")
    public final String LJFF;

    @SerializedName("select_display_type")
    public final int LJI;

    @SerializedName("stage_seconds")
    public final List<Integer> LJII;

    @SerializedName("reward_again")
    public final int LJIIIIZZ;

    @SerializedName("effective_inspire_time")
    public int LJIIIZ;

    @SerializedName("reward_info")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String LJIIJ;

    public final int LIZ() {
        return this.LJIIIZ;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LJIIIIZZ;
    }

    public final String LJFF() {
        return this.LJIIJ;
    }

    public final int LJI() {
        return this.LJI;
    }

    public final int LJII() {
        return this.LIZ;
    }

    public final int LJIIIIZZ() {
        return this.LIZIZ;
    }

    public final int LJIIIZ() {
        return this.LIZLLL;
    }

    public final boolean LJIIJ() {
        if (this.LJII == null || !(!r0.isEmpty())) {
            return false;
        }
        return true;
    }
}
