package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0CAN, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CAN {

    @SerializedName("total_enable")
    public final boolean LIZ = true;

    @SerializedName("video_talk_room_guest_xml_opt")
    public final boolean LIZIZ = true;

    @SerializedName("landscape_slide_guide_widget_load_opt")
    public final boolean LIZJ = true;

    @SerializedName("chat_match_shake_register_opt")
    public final boolean LIZLLL = true;

    @SerializedName("interactive_song_handler_opt")
    public final boolean LJ = true;

    @SerializedName("dynamic_widget_register_window_list_observe_opt")
    public final boolean LJFF = true;

    @SerializedName("data_merge_center_attach_opt")
    public final boolean LJI = true;

    public final boolean LIZ() {
        if (this.LIZ && this.LIZLLL) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        if (this.LIZ && this.LJI) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        if (this.LIZ && this.LJFF) {
            return true;
        }
        return false;
    }

    public final boolean LIZLLL() {
        if (this.LIZ && this.LJ) {
            return true;
        }
        return false;
    }

    public final boolean LJ() {
        if (this.LIZ && this.LIZJ) {
            return true;
        }
        return false;
    }
}
