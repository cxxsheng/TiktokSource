package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.mix.service.IMixHelperService;
import com.ss.android.ugc.aweme.mix.service.IMixVipService;
import com.ss.android.ugc.aweme.mix.service.MixHelperService;
import com.ss.android.ugc.aweme.mix.util.MixVipService;
import com.ss.android.ugc.aweme.payment.mix.IMixPaymentTagService;
import com.ss.android.ugc.aweme.payment.mix.MixPaymentTagUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uCk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1698990uCk {
    public static final /* synthetic */ int LIZ = 0;

    public static IMixHelperService LIZ() {
        IMixHelperService iMixHelperServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMixHelperService.class, false);
        if (serviceFromMap != null) {
            iMixHelperServiceLIZJ = (IMixHelperService) serviceFromMap;
        } else {
            iMixHelperServiceLIZJ = MixHelperService.LIZJ();
        }
        Intrinsics.checkNotNullExpressionValue(iMixHelperServiceLIZJ, "getService(...)");
        return iMixHelperServiceLIZJ;
    }

    public static IMixPaymentTagService LIZIZ() {
        IMixPaymentTagService iMixPaymentTagServiceLJIIL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMixPaymentTagService.class, false);
        if (serviceFromMap != null) {
            iMixPaymentTagServiceLJIIL = (IMixPaymentTagService) serviceFromMap;
        } else {
            iMixPaymentTagServiceLJIIL = MixPaymentTagUtils.LJIIL();
        }
        Intrinsics.checkNotNullExpressionValue(iMixPaymentTagServiceLJIIL, "getService(...)");
        return iMixPaymentTagServiceLJIIL;
    }

    public static IMixVipService LIZJ() {
        IMixVipService iMixVipServiceLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMixVipService.class, false);
        if (serviceFromMap != null) {
            iMixVipServiceLIZLLL = (IMixVipService) serviceFromMap;
        } else {
            iMixVipServiceLIZLLL = MixVipService.LIZLLL();
        }
        Intrinsics.checkNotNullExpressionValue(iMixVipServiceLIZLLL, "getService(...)");
        return iMixVipServiceLIZLLL;
    }
}
