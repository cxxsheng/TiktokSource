package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.familiar.service.BrandService;

/* renamed from: X.05fW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1451905fW {

    @SerializedName("item_1_text")
    public String LIZ;

    @SerializedName("item_2_text")
    public String LIZIZ;

    public final void LIZJ() {
        this.LIZ = "你可以知道谁看过你的{social_brand}，密友们也将知道你看过他们的{social_brand}";
    }

    public final void LIZLLL() {
        this.LIZIZ = "{social_brand}的浏览记录不会受到作品浏览记录设置的影响";
    }

    public final String LIZ() {
        BrandService brandService = BrandService.INSTANCE;
        String str = this.LIZ;
        brandService.getClass();
        return brandService.getString(str, BrandService.LIZIZ);
    }

    public final String LIZIZ() {
        BrandService brandService = BrandService.INSTANCE;
        String str = this.LIZIZ;
        brandService.getClass();
        return brandService.getString(str, BrandService.LIZIZ);
    }
}
