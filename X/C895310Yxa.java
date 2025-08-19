package X;

import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.settings.EcSearchResultCostOptV3;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yxa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C895310Yxa {
    public static final /* synthetic */ C895310Yxa LIZ = new C895310Yxa();
    public static EcommerceService LIZIZ;

    @JvmStatic
    public static EcommerceService LIZ() {
        Object orNull = ServiceManagerExt.getOrNull((Class<Object>) EcommerceService.class);
        Intrinsics.checkNotNull(orNull);
        return (EcommerceService) orNull;
    }

    @JvmStatic
    public static EcommerceService LIZIZ() {
        if (!((C895320Yxb) EcSearchResultCostOptV3.LIZIZ.getValue()).LIZ()) {
            return (EcommerceService) ServiceManagerExt.getOrNull(EcommerceService.class);
        }
        EcommerceService ecommerceService = LIZIZ;
        if (ecommerceService != null) {
            return ecommerceService;
        }
        EcommerceService ecommerceService2 = (EcommerceService) ServiceManagerExt.getOrNull(EcommerceService.class);
        LIZIZ = ecommerceService2;
        return ecommerceService2;
    }
}
