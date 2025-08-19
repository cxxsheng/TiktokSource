package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.familiar.service.BrandService;

/* renamed from: X.0lls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1374810lls {

    @SerializedName("enable")
    public Boolean LIZ = Boolean.TRUE;

    @SerializedName("button_text")
    public String LIZIZ = "⚡️ 我也发一个{social_brand}";

    @SerializedName("jump_url")
    public String LIZJ = "aweme://studio/create?shoot_way=fast_shoot_start";

    @SerializedName("display_time")
    public int LIZLLL = 1;

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZ() {
        return BrandService.INSTANCE.getString(this.LIZIZ);
    }
}
