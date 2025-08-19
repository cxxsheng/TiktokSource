package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.api.IFeedAdsPaymentTrackUtilService;
import com.ss.android.ugc.aweme.payment.service.FeedAdsPaymentTrackUtilService;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JdJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C500540JdJ implements IFeedAdsPaymentTrackUtilService {
    public static final C500540JdJ LIZIZ = new C500540JdJ();
    public final /* synthetic */ IFeedAdsPaymentTrackUtilService LIZ;

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedAdsPaymentTrackUtilService
    public final void LIZ(String label, List<String> linkList) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(linkList, "linkList");
        this.LIZ.LIZ(label, linkList);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedAdsPaymentTrackUtilService
    public final Map<String, String> LIZIZ(Aweme aweme, String str) {
        return this.LIZ.LIZIZ(aweme, str);
    }

    public C500540JdJ() {
        IFeedAdsPaymentTrackUtilService iFeedAdsPaymentTrackUtilServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedAdsPaymentTrackUtilService.class, false);
        if (serviceFromMap != null) {
            iFeedAdsPaymentTrackUtilServiceLIZJ = (IFeedAdsPaymentTrackUtilService) serviceFromMap;
        } else {
            iFeedAdsPaymentTrackUtilServiceLIZJ = FeedAdsPaymentTrackUtilService.LIZJ();
        }
        this.LIZ = iFeedAdsPaymentTrackUtilServiceLIZJ == null ? new IFeedAdsPaymentTrackUtilService() { // from class: X.0JdI
            @Override // com.ss.android.ugc.aweme.payment.api.IFeedAdsPaymentTrackUtilService
            public final void LIZ(String label, List<String> linkList) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(linkList, "linkList");
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IFeedAdsPaymentTrackUtilService
            public final Map<String, String> LIZIZ(Aweme aweme, String str) {
                return MapsKt__MapsKt.emptyMap();
            }
        } : iFeedAdsPaymentTrackUtilServiceLIZJ;
    }
}
