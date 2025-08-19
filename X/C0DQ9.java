package X;

import com.bytedance.android.shopping.inflow.product.model.FeedCardUser;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.0DQ9, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DQ9 {

    @SerializedName("type")
    public final Integer LIZ;

    @SerializedName("id")
    public final Integer LIZIZ;

    @SerializedName("product")
    public final C0DQ7 LIZJ;

    @SerializedName("rank")
    public final C0D37 LIZLLL;

    @SerializedName("user")
    public final FeedCardUser LJ;

    @SerializedName("shop")
    public final C343070DQg LJFF;

    @SerializedName("live")
    public final C343160DQp LJI;

    @SerializedName("products")
    public final List<C0DQ7> LJII;

    @SerializedName("coupon")
    public final C343110DQk LJIIIIZZ;

    @SerializedName("promotion")
    public final C0DN0 LJIIIZ;

    @SerializedName("promotions")
    public final List<C0DN0> LJIIJ;

    @SerializedName("MarketingData")
    public final String LJIIJJI;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C0DQH LJIIL;

    public final C0DQH LIZ() {
        return this.LJIIL;
    }

    public final C0DQ7 LIZIZ() {
        return this.LIZJ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public final FeedCardUser LIZLLL() {
        return this.LJ;
    }
}
