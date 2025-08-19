package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.15ad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20588815ad {

    @SerializedName("order_id")
    public final Long LIZ;

    @SerializedName("product_id")
    public final Long LIZIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZJ;

    @SerializedName("rank_shop")
    public final Long LIZLLL;

    @SerializedName("rank_logistic")
    public final Long LJ;

    @SerializedName("rank_good")
    public final Long LJFF;

    @SerializedName("photos")
    public final String LJI;

    @SerializedName("videos")
    public final String LJII;

    @SerializedName("anonymous")
    public final Long LJIIIIZZ;

    @SerializedName("content_count")
    public final Long LJIIIZ;

    @SerializedName("product_price")
    public final String LJIIJ;

    @SerializedName("product_sales")
    public final String LJIIJJI;

    @SerializedName("product_images")
    public final List<String> LJIIL;

    @SerializedName("product_title")
    public final String LJIILIIL;

    @SerializedName(MiPushMessage.KEY_TOPIC)
    public final String LJIILJJIL;

    @SerializedName("from_reason_select")
    public final Boolean LJIILL;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final Long LIZIZ() {
        return this.LJIIIZ;
    }

    public final Boolean LIZJ() {
        return this.LJIILL;
    }

    public final Long LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final String LJFF() {
        return this.LJIIJ;
    }

    public final Long LJI() {
        return this.LIZIZ;
    }

    public final List<String> LJII() {
        return this.LJIIL;
    }

    public final String LJIIIIZZ() {
        return this.LJIILIIL;
    }

    public final Long LJIIIZ() {
        return this.LJFF;
    }

    public final Long LJIIJ() {
        return this.LJ;
    }

    public final Long LJIIJJI() {
        return this.LIZLLL;
    }

    public final String LJIIL() {
        return this.LJIIJJI;
    }

    public final String LJIILIIL() {
        return this.LJIILJJIL;
    }

    public final String LJIILJJIL() {
        return this.LJII;
    }

    public final Long LJIILL() {
        return this.LJIIIIZZ;
    }

    public C20588815ad() {
        this(null, null, null, null, null, null, null, null, 0L, 0L, null, null, null, null, null, Boolean.FALSE);
    }

    public C20588815ad(Long l, Long l2, String str, Long l3, Long l4, Long l5, String str2, String str3, Long l6, Long l7, String str4, String str5, List<String> list, String str6, String str7, Boolean bool) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = str;
        this.LIZLLL = l3;
        this.LJ = l4;
        this.LJFF = l5;
        this.LJI = str2;
        this.LJII = str3;
        this.LJIIIIZZ = l6;
        this.LJIIIZ = l7;
        this.LJIIJ = str4;
        this.LJIIJJI = str5;
        this.LJIIL = list;
        this.LJIILIIL = str6;
        this.LJIILJJIL = str7;
        this.LJIILL = bool;
    }
}
