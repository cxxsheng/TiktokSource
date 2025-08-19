package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.api.IAdsPaymentTrackUtilService;
import com.ss.android.ugc.aweme.payment.service.AdsPaymentTrackUtilService;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0UZg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778570UZg implements IAdsPaymentTrackUtilService {
    public static final C778570UZg LIZIZ = new C778570UZg();
    public final /* synthetic */ IAdsPaymentTrackUtilService LIZ;

    @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentTrackUtilService
    public final Map LIZ(Aweme aweme, String str, String str2, String str3, Map map, boolean z) {
        return this.LIZ.LIZ(aweme, str, str2, str3, map, z);
    }

    public C778570UZg() {
        IAdsPaymentTrackUtilService iAdsPaymentTrackUtilServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdsPaymentTrackUtilService.class, false);
        if (serviceFromMap != null) {
            iAdsPaymentTrackUtilServiceLIZIZ = (IAdsPaymentTrackUtilService) serviceFromMap;
        } else {
            iAdsPaymentTrackUtilServiceLIZIZ = AdsPaymentTrackUtilService.LIZIZ();
        }
        this.LIZ = iAdsPaymentTrackUtilServiceLIZIZ == null ? new IAdsPaymentTrackUtilService() { // from class: X.0UWa
            @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentTrackUtilService
            public final Map LIZ(Aweme aweme, String str, String str2, String str3, Map map, boolean z) {
                return new LinkedHashMap();
            }
        } : iAdsPaymentTrackUtilServiceLIZIZ;
    }
}
