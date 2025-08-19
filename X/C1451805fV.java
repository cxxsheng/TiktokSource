package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.05fV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1451805fV {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ = "浏览记录新体验✨";

    @SerializedName("style_1")
    public final C1451905fW LIZIZ;

    @SerializedName("style_2")
    public final C1451905fW LIZJ;

    @SerializedName("i_know_button_title")
    public final String LIZLLL;

    @SerializedName("to_see_button_title")
    public final String LJ;

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final C1451905fW LIZJ() {
        return this.LIZIZ;
    }

    public final C1451905fW LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        BrandService brandService = BrandService.INSTANCE;
        String str = this.LIZ;
        brandService.getClass();
        return brandService.getString(str, BrandService.LIZIZ);
    }

    public C1451805fV() {
        C1451905fW c1451905fW = new C1451905fW();
        c1451905fW.LIZJ();
        c1451905fW.LIZLLL();
        this.LIZIZ = c1451905fW;
        C1451905fW c1451905fW2 = new C1451905fW();
        c1451905fW2.LIZJ();
        c1451905fW2.LIZLLL();
        this.LIZJ = c1451905fW2;
        this.LIZLLL = "我知道了";
        this.LJ = "去看看";
    }
}
