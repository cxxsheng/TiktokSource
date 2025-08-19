package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.17GQ, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17GQ {

    @SerializedName("inviter_title")
    public String LIZ = "";

    @SerializedName("inviter_subtitle")
    public String LIZIZ = "";

    @SerializedName("inviter_explain_image")
    public String LIZJ;

    @SerializedName("receiver_title")
    public String LIZLLL;

    @SerializedName("receiver_subtitle")
    public String LJ;

    @SerializedName("receiver_explain_image")
    public String LJFF;

    @SerializedName("intercom_comment_intro_enable")
    public boolean LJI;

    @SerializedName("intercom_comment_audience_status_sync")
    public boolean LJII;

    @SerializedName("intercom_comment_intro_lynx_url")
    public String LJIIIIZZ;

    @SerializedName("intercom_comment_intro_version")
    public int LJIIIZ;

    public final boolean LIZ() {
        return this.LJII;
    }

    public final boolean LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LJIIIIZZ;
    }

    public final int LIZLLL() {
        return this.LJIIIZ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public final String LJII() {
        return this.LJFF;
    }

    public final String LJIIIIZZ() {
        return this.LJ;
    }

    public final String LJIIIZ() {
        return this.LIZLLL;
    }

    public C17GQ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        String str = C14OD.LIZ;
        String str2 = C14OD.LIZ;
        sb.append(str2);
        sb.append("/obj/live-android/ttlive_inter_comment_caption.png");
        this.LIZJ = StringBuilderCache.release(sb);
        this.LIZLLL = "";
        this.LJ = "";
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append(str2);
        sb2.append("/obj/live-android/ttlive_inter_comment_caption.png");
        this.LJFF = StringBuilderCache.release(sb2);
        this.LJI = true;
        this.LJIIIIZZ = "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fmono%2Flynx%2Fcommunity_intercom_lynx_douyin%2Fpages%2Frule_intro%2Ftemplate.js&gravity=bottom&type=popup&rate_height=365&radius=8&pull_down_close=1&pull_down_indicator_not_show=1";
        this.LJIIIZ = 1;
    }
}
