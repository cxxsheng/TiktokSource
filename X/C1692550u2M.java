package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.ugc.aweme.BuyButtonStruct;
import com.ss.ugc.aweme.MarketingInfo;
import com.ss.ugc.aweme.ProductPriceInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u2M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1692550u2M {

    @SerializedName("id")
    public long LIZ;

    @SerializedName("biz")
    public int LIZJ;

    @SerializedName("cover_url")
    public UrlModel LJ;

    @SerializedName("price_info")
    public ProductPriceInfo LJFF;

    @SerializedName("button_info")
    public BuyButtonStruct LJI;

    @SerializedName("market_info")
    public MarketingInfo LJII;
    public List<String> LJIIIIZZ;
    public String LJIIIZ;
    public UrlModel LJIIJ;

    @SerializedName("id_Str")
    public String LIZIZ = "0";

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZLLL = "";

    public final BuyButtonStruct LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final UrlModel LIZJ() {
        return this.LJ;
    }

    public final long LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final MarketingInfo LJFF() {
        return this.LJII;
    }

    public final ProductPriceInfo LJI() {
        return this.LJFF;
    }

    public final void LJII(BuyButtonStruct buyButtonStruct) {
        this.LJI = buyButtonStruct;
    }

    public final void LJIIIZ(UrlModel urlModel) {
        this.LJ = urlModel;
    }

    public final void LJIIJ(long j) {
        this.LIZ = j;
    }

    public final void LJIIL(MarketingInfo marketingInfo) {
        this.LJII = marketingInfo;
    }

    public final void LJIILIIL(ProductPriceInfo productPriceInfo) {
        this.LJFF = productPriceInfo;
    }

    public final void LJIIIIZZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZLLL = str;
    }

    public final void LJIIJJI(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }
}
