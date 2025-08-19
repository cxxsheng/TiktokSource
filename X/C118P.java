package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.familiar.service.BrandService;

/* renamed from: X.118P, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C118P {

    @SerializedName("title_apply")
    public String LIZ = "成为朋友后，可以查看对方的{social_brand}";

    @SerializedName("banner_url")
    public String LIZIZ = "https://p3.douyinpic.com/aweme-client-static-resource/mate_onboarding_request_panel_colored_icon.png~tplv-obj.image";

    @SerializedName("banner_url_dark")
    public String LIZJ = "https://p3.douyinpic.com/aweme-client-static-resource/mate_onboarding_request_panel_colored_icon_dark.png~tplv-obj.image";

    @SerializedName("btn_title")
    public String LIZLLL = "我知道了";

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final void LJ() {
        this.LIZIZ = "https://p3.douyinpic.com/aweme-client-static-resource/mate_onboarding_request_panel_colored_icon.png~tplv-obj.image";
    }

    public final void LJFF() {
        this.LIZJ = "https://p3.douyinpic.com/aweme-client-static-resource/mate_onboarding_request_panel_colored_icon_dark.png~tplv-obj.image";
    }

    public final void LJI() {
        this.LIZLLL = "我知道了";
    }

    public final void LJII() {
        this.LIZ = "成为朋友后，可以查看对方的{social_brand}";
    }

    public final String LIZJ() {
        return BrandService.INSTANCE.getString(this.LIZLLL);
    }

    public final String LIZLLL() {
        return BrandService.INSTANCE.getString(this.LIZ);
    }
}
