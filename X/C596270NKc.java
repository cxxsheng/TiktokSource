package X;

import com.bytedance.android.shopping.infeed.data.idl.ImageURL;
import com.bytedance.android.shopping.infeed.data.idl.ProductRecReasonCustom;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0NKc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C596270NKc {

    @SerializedName("type")
    public final Integer LIZ;

    @SerializedName("type_name")
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LIZJ;

    @SerializedName("content_color")
    public String LIZLLL;

    @SerializedName("cover")
    public final ImageURL LJ;

    @SerializedName("link")
    public final String LJFF;

    @SerializedName("author")
    public final String LJI;

    @SerializedName("sec_author_id")
    public final String LJII;

    @SerializedName("rank_id")
    public final String LJIIIIZZ;

    @SerializedName("rank_no")
    public final Integer LJIIIZ;

    @SerializedName("selling_points_info")
    public final String LJIIJ;

    @SerializedName("comment_counts")
    public final Integer LJIIJJI;

    @SerializedName("tag_track_param")
    public final String LJIIL;

    @SerializedName("header")
    public final String LJIILIIL;

    @SerializedName("custom")
    public final ProductRecReasonCustom LJIILJJIL;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final ImageURL LIZJ() {
        return this.LJ;
    }

    public final ProductRecReasonCustom LIZLLL() {
        return this.LJIILJJIL;
    }

    public final String LJ() {
        return this.LJIILIIL;
    }

    public final String LJFF() {
        return this.LJIIL;
    }

    public final Integer LJI() {
        return this.LIZ;
    }

    public final String LJII() {
        return this.LIZIZ;
    }
}
