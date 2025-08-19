package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;

/* renamed from: X.07FN, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07FN {

    @SerializedName("style")
    public int LIZ;

    @SerializedName("entrance_style")
    public int LJFF;

    @SerializedName("feedback_text")
    public String LIZIZ = "优化直播推荐";

    @SerializedName("skip_times")
    public int LIZJ = 3;

    @SerializedName("disappear_time")
    public long LIZLLL = PageSessionHandleDelay.DEFAULT;

    @SerializedName("feedback_url")
    public String LJ = "sslocal://webcast_lynxview?type=fullscreen&url=https%3A%2F%2Ftosv.byted.org%2Fobj%2Fgecko-internal%2Fwebcast%2Fmono%2Flynx%2Fdouyin_lynx_community%2Fppe_live_feedback%2Ftemplate%2Fpages%2Fstable_feedback%2Ftemplate.js&fallback_url=https%3A%2F%2Ftosv.byted.org%2Fobj%2Fgecko-internal%2Fwebcast%2Fmono%2Flynx%2Fdouyin_lynx_community%2Fppe_live_feedback%2Ftemplate%2Fpages%2Fstable_feedback%2Findex.html&hide_nav_bar=1&trans_status_bar=1&web_bg_color=%23ff000000";

    @SerializedName("dislike_unfold")
    public Boolean LJI = Boolean.FALSE;

    public final long LIZ() {
        return this.LIZLLL;
    }

    public final Boolean LIZIZ() {
        return this.LJI;
    }

    public final int LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final int LJFF() {
        return this.LIZJ;
    }

    public final int LJI() {
        return this.LIZ;
    }
}
