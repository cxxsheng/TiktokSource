package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.familiar.service.BrandService;

/* renamed from: X.1D21, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D21 {

    @SerializedName("my_sub_tab_empty_title")
    public final String LIZ = "暂无{social_brand}";

    @SerializedName("my_sub_tab_empty_sub_title")
    public final String LIZIZ = "发布的{social_brand}会展示在这里";

    @SerializedName("other_sub_tab_empty_title")
    public final String LIZJ = "暂无{social_brand}";

    @SerializedName("other_sub_tab_empty_sub_title")
    public final String LIZLLL = "对方还没有发布{social_brand}";

    public final String LIZ() {
        return BrandService.INSTANCE.getString(this.LIZ);
    }

    public final String LIZIZ() {
        return BrandService.INSTANCE.getString(this.LIZLLL);
    }

    public final String LIZJ() {
        return BrandService.INSTANCE.getString(this.LIZJ);
    }
}
