package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;

/* renamed from: X.0kne, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1337470kne {

    @SerializedName("music_detail_header_matched_pgc_song_prefix")
    public String LIZ = "包含歌曲";

    @SerializedName("music_detail_header_diversion_btn_title")
    public String LIZIZ = "去汽水听完整版";

    @SerializedName("music_detail_header_old_user_diversion_btn_title")
    public String LIZJ = "去汽水听完整版";

    @SerializedName("music_detail_header_collect_to_luna_btn_title")
    public String LIZLLL = "添加到汽水音乐";

    @SerializedName("music_detail_header_collect_to_luna_toast_title")
    public String LJ = "已添加到汽水音乐";

    @SerializedName("music_detail_header_collect_to_luna_toast_guide_text")
    public String LJFF = "去汽水听";

    @SerializedName("music_detail_header_collected_music_btn_title")
    public String LJI = "已收藏";

    @SerializedName("music_detail_header_collect_music_btn_title")
    public String LJII = "收藏原声";

    @SerializedName("music_detail_header_collected_to_luna_btn_title")
    public String LJIIIIZZ = "已添加";

    @SerializedName("music_detail_header_mv_new_user_diversion_btn_title")
    public String LJIIIZ = "去汽水看完整版MV";

    @SerializedName("music_detail_header_old_user_mv_diversion_btn_title")
    public String LJIIJ = "去汽水看完整版MV";

    @SerializedName("music_detail_header_append_playlist_button_protect_duration")
    public float LJIIJJI = 24.0f;

    public final float LIZ() {
        return this.LJIIJJI;
    }

    public final String LIZLLL() {
        return this.LJII;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        String str;
        if (GuideUseLunaUtils.LJIL(false)) {
            str = this.LJIIJ;
        } else {
            str = this.LJIIIZ;
        }
        if (str == null) {
            return "去汽水看完整版MV";
        }
        return str;
    }

    public final String LIZJ() {
        String str;
        if (GuideUseLunaUtils.LJIL(false)) {
            str = this.LIZJ;
        } else {
            str = this.LIZIZ;
        }
        if (str == null) {
            return "去汽水听完整版";
        }
        return str;
    }
}
