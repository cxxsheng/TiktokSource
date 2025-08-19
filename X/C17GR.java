package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.17GR, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17GR {

    @SerializedName("enable")
    public Boolean LIZ;

    @SerializedName("inviter_title")
    public String LIZIZ;

    @SerializedName("inviter_subtitle")
    public String LIZJ;

    @SerializedName("inviter_explain_image")
    public String LIZLLL;

    @SerializedName("receiver_title")
    public String LJ;

    @SerializedName("receiver_subtitle")
    public String LJFF;

    @SerializedName("receiver_explain_image")
    public String LJI;

    @SerializedName("intercom_comment_intro_enable")
    public Boolean LJII;

    @SerializedName("intercom_comment_audience_status_sync")
    public Boolean LJIIIIZZ;

    @SerializedName("intercom_comment_intro_lynx_url")
    public String LJIIIZ;

    @SerializedName("intercom_comment_intro_version")
    public Integer LJIIJ;

    public C17GR() {
        Boolean bool = Boolean.TRUE;
        this.LIZ = bool;
        this.LIZIZ = "";
        this.LIZJ = "";
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_inter_comment_caption.png");
        this.LIZLLL = StringBuilderCache.release(sb);
        this.LJ = "";
        this.LJFF = "";
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb2.append("/obj/live-android/ttlive_inter_comment_caption.png");
        this.LJI = StringBuilderCache.release(sb2);
        this.LJII = bool;
        this.LJIIIIZZ = Boolean.FALSE;
        this.LJIIIZ = "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fmono%2Flynx%2Fcommunity_intercom_lynx_douyin%2Fpages%2Frule_intro%2Ftemplate.js&gravity=bottom&type=popup&rate_height=365&radius=8&pull_down_close=1&pull_down_indicator_not_show=1";
        this.LJIIJ = 1;
    }
}
