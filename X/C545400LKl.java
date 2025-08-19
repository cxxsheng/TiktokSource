package X;

import com.ss.android.ugc.aweme.familiar.service.BrandService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LKl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C545400LKl {
    public final String LIZ;
    public final String LIZIZ;

    public C545400LKl() {
        BrandService brandService = BrandService.INSTANCE;
        brandService.getClass();
        String textInfo = brandService.getString("晒出我的密友{social_brand}", BrandService.LIZIZ);
        Intrinsics.checkNotNullParameter(textInfo, "textInfo");
        this.LIZ = textInfo;
        this.LIZIZ = "fm7322306943308041522";
    }
}
