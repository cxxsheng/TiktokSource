package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yr5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C891280Yr5 {
    @JvmStatic
    public static C891590Yra LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        return (C891590Yra) ViewModelProviders.of(fragmentActivity).get(C891590Yra.class);
    }

    @JvmStatic
    public static String LIZIZ(FragmentActivity fragmentActivity) {
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null && ecommerceServiceLIZIZ.LJJIIZ(fragmentActivity)) {
            return "light";
        }
        String strCurrentSkinName = TiktokSkinHelper.currentSkinName();
        Intrinsics.checkNotNull(strCurrentSkinName);
        return strCurrentSkinName;
    }
}
