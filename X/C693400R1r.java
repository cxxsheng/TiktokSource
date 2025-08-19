package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.ISocialBrandService;
import java.util.Map;

/* renamed from: X.0R1r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C693400R1r {

    @SerializedName("subtitle_text")
    public final String LIZ = "生活{social_brand}，分享给关心你的朋友们";

    @SerializedName("button_text")
    public final String LIZIZ = "开始拍摄";

    @SerializedName("icon_url")
    public final String LIZJ = "https://p3.douyinpic.com/aweme-client-static-resource/friends_daily_camera_mask_icon.png~tplv-obj.image";

    @SerializedName("mask_page_show_count")
    public final int LIZLLL = 2;

    @SerializedName("mask_page_hide_delay")
    public final int LJ = 5000;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return ISocialBrandService.DefaultImpls.replaceBrand$default(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).socialBrandService(), this.LIZ, (Map) null, 2, (Object) null);
    }
}
