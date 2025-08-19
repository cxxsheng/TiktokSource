package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.closefriends.moment.api.VisitorListForVideo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;

/* renamed from: X.0mZQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1405530mZQ {

    @SerializedName("status_code")
    public int LIZ;

    @SerializedName("status_msg")
    public String LIZIZ;

    @SerializedName("data")
    public List<Aweme> LIZJ;

    @SerializedName("has_more")
    public boolean LIZLLL;

    @SerializedName("max_timestamp")
    public long LJ;

    @SerializedName("min_timestamp")
    public long LJFF;

    @SerializedName("show_mask")
    public boolean LJI;

    @SerializedName("expire_timestamp")
    public long LJII;

    @SerializedName("start_timestamp")
    public long LJIIIIZZ;

    @SerializedName("recall_period_time")
    public long LJIIIZ;

    @SerializedName("visit_list")
    public List<VisitorListForVideo> LJIIJ;

    @SerializedName("visit_list_hide")
    public boolean LJIIJJI;

    @SerializedName("unread_count")
    public Integer LJIIL;

    @SerializedName("toast")
    public String LJIILIIL;

    @SerializedName("sky_win_cursor")
    public String LJIILJJIL;

    @SerializedName("last_author_id")
    public Long LJIILL;

    @SerializedName("insert_cursor")
    public Long LJIILLIIL;

    @SerializedName("data_source")
    public Integer LJIIZILJ;

    public final List<Aweme> LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final Long LIZJ() {
        return this.LJIILLIIL;
    }

    public final Long LIZLLL() {
        return this.LJIILL;
    }

    public final long LJ() {
        return this.LJFF;
    }

    public final int LJFF() {
        return this.LIZ;
    }

    public final List<VisitorListForVideo> LJI() {
        return this.LJIIJ;
    }

    public final void LJII(List<Aweme> list) {
        this.LIZJ = list;
    }
}
