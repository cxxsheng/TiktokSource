package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0xNk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1821130xNk {
    public static final C1821120xNj LJIILJJIL = new C1821120xNj();

    @SerializedName("voip_enable_old_version_screen_btn_show")
    public int LIZ;

    @SerializedName("voip_audio_calling_enable_feed")
    public int LIZIZ;

    @SerializedName("voip_calling_enable_feed")
    public int LIZJ;

    @SerializedName("feed_share_volume_change_on_call")
    public int LJIIJ;

    @SerializedName("rtv_remove_feed_share_msg_receive")
    public int LJIILIIL;

    @SerializedName("voip_feed_share_origin_mic_volume")
    public int LIZLLL = 100;

    @SerializedName("voip_feed_share_origin_video_volume")
    public int LJ = 80;

    @SerializedName("rtv_interaction_invitation_remind_time_interval")
    public List<Integer> LJFF = CollectionsKt__CollectionsKt.arrayListOf(5, 5);

    @SerializedName("rtv_interaction_invitation_bubble_show_duration")
    public int LJI = 5;

    @SerializedName("feed_share_effect_emoji_show")
    public int LJII = 1;

    @SerializedName("rtv_interaction_enlared_preview_bubble_show_duration")
    public int LJIIIIZZ = 4;

    @SerializedName("voip_feed_message_list_count_maximum")
    public int LJIIIZ = 30;

    @SerializedName("feed_share_emoji_show_list")
    public List<String> LJIIJJI = new ArrayList();

    @SerializedName("feed_share_emoji_show_list_valid")
    public int LJIIL = 1;

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LJII;
    }

    public final List<String> LIZLLL() {
        return this.LJIIJJI;
    }

    public final int LJ() {
        return this.LJIIL;
    }

    public final int LJFF() {
        return this.LIZLLL;
    }

    public final int LJI() {
        return this.LJIIJ;
    }

    public final int LJII() {
        return this.LJI;
    }

    public final List<Integer> LJIIIIZZ() {
        return this.LJFF;
    }

    public final int LJIIIZ() {
        return this.LJIIIIZZ;
    }

    public final int LJIIJ() {
        return this.LJIILIIL;
    }

    public final int LJIIJJI() {
        return this.LJIIIZ;
    }
}
