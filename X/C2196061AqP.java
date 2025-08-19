package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.abtest.bean.DownloadComplianceKeysButtonTextChange;

/* renamed from: X.1AqP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2196061AqP {

    @SerializedName("is_luna_installation_expiration_report")
    public int LJIIJJI;

    @SerializedName("musician_guide_use_luna_btn_text_new_user")
    public String LJIILIIL;

    @SerializedName("musician_guide_use_luna_btn_text_old_user")
    public String LJIILJJIL;

    @SerializedName("dsp_feed_card_show_delay")
    public int LIZ = 3;

    @SerializedName("dsp_feed_card_show_duration")
    public int LIZIZ = 20;

    @SerializedName("dsp_feed_card_show_count")
    public int LIZJ = 20;

    @SerializedName("dsp_feed_card_show_interval")
    public float LIZLLL = 1.0f;

    @SerializedName("dsp_feed_card_title")
    public String LJ = "汽水音乐";

    @SerializedName("dsp_feed_card_subtitle")
    public String LJFF = "抖音官方出品";

    @SerializedName("dsp_feed_card_use_luna_installed")
    public String LJI = "去打开";

    @SerializedName("dsp_feed_card_use_luna_not_installed")
    public String LJII = "去下载";

    @SerializedName("dsp_feed_anchor_title_left")
    public String LJIIIIZZ = "汽水音乐";

    @SerializedName("dsp_feed_anchor_title_right")
    public String LJIIIZ = "去听完整版";

    @SerializedName("luna_installation_expiration_report_time")
    public int LJIIJ = 10;

    @SerializedName("music_detail_origin_sound_tag")
    public String LJIIL = "创作的原声";

    public final String LIZ() {
        return this.LJIIIZ;
    }

    public final String LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final float LJFF() {
        return this.LIZLLL;
    }

    public final String LJI() {
        return this.LJFF;
    }

    public final String LJII() {
        return this.LJ;
    }

    public final String LJIIIIZZ() {
        return this.LJI;
    }

    public final String LJIIIZ() {
        return this.LJII;
    }

    public final int LJIIJ() {
        return this.LJIIJ;
    }

    public final String LJIIJJI() {
        return this.LJIIL;
    }

    public final String LJIIL() {
        return this.LJIILIIL;
    }

    public final String LJIILIIL() {
        return this.LJIILJJIL;
    }

    public final int LJIILJJIL() {
        return this.LJIIJJI;
    }

    public C2196061AqP() {
        String str;
        String str2 = "邀请你去听歌";
        if (DownloadComplianceKeysButtonTextChange.LIZ()) {
            str = "邀请你下载汽水听歌";
        } else if (DownloadComplianceKeysButtonTextChange.LIZIZ()) {
            str = "邀请你去听歌";
        } else {
            str = "邀请你来汽水听歌";
        }
        this.LJIILIIL = str;
        if (DownloadComplianceKeysButtonTextChange.LIZ()) {
            str2 = "邀请你下载汽水听歌";
        } else if (!DownloadComplianceKeysButtonTextChange.LIZIZ()) {
            str2 = "邀请你来汽水听歌";
        }
        this.LJIILJJIL = str2;
    }
}
