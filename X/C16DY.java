package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.feed.PoiRankFeedResStruct;

/* renamed from: X.16DY, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16DY {

    @SerializedName("rank_code")
    public String LIZIZ;

    @SerializedName("genre")
    public String LIZJ;

    @SerializedName("tab")
    public String LIZLLL;

    @SerializedName("detail_rank")
    public String LJ;

    @SerializedName("rank_index")
    public String LJFF;

    @SerializedName("city_code")
    public String LJI;

    @SerializedName("new_frequency_control")
    public int LJII;

    @SerializedName("rank_type")
    public final int LJIIJ;

    @SerializedName("same_ip_rank_feed_bar_show_times")
    public final int LJIIJJI;

    @SerializedName("ip_name")
    public final String LJIIL;

    @SerializedName("ip_theme")
    public final String LJIILIIL;

    @SerializedName("scene_type")
    public int LIZ = 10;

    @SerializedName("rank_feed_bar_show_times")
    public int LJIIIIZZ = 3;

    @SerializedName("rank_category_show_times")
    public int LJIIIZ = 1;

    public final String LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LJIIL;
    }

    public final String LJ() {
        return this.LJIILIIL;
    }

    public final int LJFF() {
        return this.LJII;
    }

    public final int LJI() {
        return this.LJIIIZ;
    }

    public final String LJII() {
        return this.LIZIZ;
    }

    public final int LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public final String LJIIIZ() {
        return this.LJFF;
    }

    public final int LJIIJ() {
        return this.LJIIJ;
    }

    public final int LJIIJJI() {
        return this.LJIIJJI;
    }

    public final int LJIIL() {
        return this.LIZ;
    }

    public final String LJIILIIL() {
        return this.LIZLLL;
    }

    public C16DY() {
        PoiRankFeedResStruct.Companion.getClass();
        this.LJIIJ = PoiRankFeedResStruct.RANK_TYPE_DATA;
        this.LJIIJJI = 1;
    }
}
