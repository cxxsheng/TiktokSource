package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.1E3n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2279361E3n {

    @SerializedName("anchor_exp_group")
    public int LIZ;

    @SerializedName("faq_schema")
    public String LJII;

    @SerializedName("asr_word_count_to_check_keyword")
    public int LJIIIZ;

    @SerializedName("use_user_action_to_check_keyword")
    public boolean LJIIJ;

    @SerializedName("enable_feed_keyword_audio_opt")
    public boolean LJIIJJI;

    @SerializedName("cache_audio_data_cnt")
    public int LJIILIIL;

    @SerializedName("asr_idle_duration_limit")
    public int LIZIZ = 2;

    @SerializedName("asr_duration_limit")
    public int LIZJ = 3;

    @SerializedName(Constants.APP_ID)
    public String LIZLLL = "";

    @SerializedName("app_token")
    public String LJ = "";

    @SerializedName("cluster")
    public String LJFF = "";

    @SerializedName("kws_user_params")
    public String LJI = "";

    @SerializedName("user_action_cnt")
    public int LJIIIIZZ = 10;

    @SerializedName("audio_collector_buffer_size")
    public int LJIIL = 250000;

    @SerializedName("mock_asr_result")
    public String LJIILJJIL = "";

    public final int LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final int LJFF() {
        return this.LJIIIZ;
    }

    public final int LJI() {
        return this.LJIIL;
    }

    public final int LJII() {
        return this.LJIILIIL;
    }

    public final String LJIIIIZZ() {
        return this.LJFF;
    }

    public final boolean LJIIIZ() {
        return this.LJIIJJI;
    }

    public final String LJIIJ() {
        return this.LJII;
    }

    public final String LJIIJJI() {
        return this.LJI;
    }

    public final String LJIIL() {
        return this.LJIILJJIL;
    }

    public final boolean LJIILIIL() {
        return this.LJIIJ;
    }

    public final int LJIILJJIL() {
        return this.LJIIIIZZ;
    }
}
