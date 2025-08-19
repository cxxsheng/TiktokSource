package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.0cnP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1029800cnP {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("cover")
    public final UrlModel LIZJ;

    @SerializedName("price")
    public final C1029830cnS LIZLLL;

    @SerializedName("tags")
    public final List<C1029810cnQ> LJ;

    @SerializedName("rec_reason")
    public final C1029820cnR LJFF;

    @SerializedName("promotion_id")
    public final String LJI;

    @SerializedName("product_id")
    public final String LJII;

    @SerializedName("sales")
    public final int LJIIIIZZ;

    @SerializedName("sales_text")
    public final String LJIIIZ;

    public final UrlModel LIZ() {
        return this.LIZJ;
    }

    public final C1029830cnS LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LJII;
    }

    public final C1029820cnR LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LJIIIZ;
    }

    public final List<C1029810cnQ> LJFF() {
        return this.LJ;
    }

    public final String LJI() {
        return this.LIZIZ;
    }
}
