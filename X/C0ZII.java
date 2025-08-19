package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZII, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZII {
    public static void LIZ(C0ZF3 cachalotEngine, boolean z) {
        Intrinsics.checkNotNullParameter(cachalotEngine, "cachalotEngine");
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null) {
            CachalotContext cachalotContext = cachalotEngine.k;
            Intrinsics.checkNotNull(cachalotContext);
            if (ecommerceServiceLIZIZ.LJJIIZ(cachalotContext.LIZJ)) {
                if (z) {
                    CachalotContext cachalotContext2 = cachalotEngine.k;
                    Intrinsics.checkNotNull(cachalotContext2);
                    if (C0ZIX.LIZ(cachalotContext2.LIZJ)) {
                        View view = cachalotEngine.b;
                        CachalotContext cachalotContext3 = cachalotEngine.k;
                        Intrinsics.checkNotNull(cachalotContext3);
                        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(cachalotContext3.LIZJ, R.color.__res_0x7f06188d));
                        return;
                    }
                    View view2 = cachalotEngine.b;
                    CachalotContext cachalotContext4 = cachalotEngine.k;
                    Intrinsics.checkNotNull(cachalotContext4);
                    view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(cachalotContext4.LIZJ, R.color.__res_0x7f0617a2));
                    return;
                }
                View view3 = cachalotEngine.b;
                CachalotContext cachalotContext5 = cachalotEngine.k;
                Intrinsics.checkNotNull(cachalotContext5);
                view3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(cachalotContext5.LIZJ, R.color.__res_0x7f0617a8));
                return;
            }
        }
        View view4 = cachalotEngine.b;
        CachalotContext cachalotContext6 = cachalotEngine.k;
        Intrinsics.checkNotNull(cachalotContext6);
        view4.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(cachalotContext6.LIZJ, R.color.__res_0x7f061905));
    }
}
