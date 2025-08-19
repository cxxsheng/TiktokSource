package X;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mYA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1404750mYA {
    public static String LIZ(String str, Integer num, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iLIZJ = C1405120mYl.LIZIZ.LIZJ();
        if (num != null && num.intValue() == iLIZJ) {
            if (MomentService.INSTANCE.LJFF()) {
                return BrandService.INSTANCE.getString(R.string.__res_0x7f115e17);
            }
            BrandService brandService = BrandService.INSTANCE;
            brandService.getClass();
            return brandService.getString(R.string.__res_0x7f115e13, BrandService.LIZIZ);
        }
        if (PrivacyPermissionService.LIZIZ.LJIIZILJ(num)) {
            BrandService brandService2 = BrandService.INSTANCE;
            brandService2.getClass();
            return brandService2.getString(R.string.__res_0x7f115e12, BrandService.LIZIZ);
        }
        if (MomentService.INSTANCE.LJFF()) {
            return BrandService.INSTANCE.getString(R.string.__res_0x7f115e17);
        }
        BrandService brandService3 = BrandService.INSTANCE;
        if (str == null) {
            brandService3.getClass();
            str = brandService3.getString(R.string.__res_0x7f115e0f, BrandService.LIZIZ);
        }
        return brandService3.getString(str);
    }
}
