package X;

import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.service.LocalPromotionServiceImpl;
import com.ss.android.ugc.aweme.commercialize.locallife.ILocalPromotionService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eGS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1086250eGS {
    /* JADX WARN: Type inference failed for: r0v26, types: [T, kotlin.Unit] */
    public static boolean LIZ(Aweme aweme, SharePackage sharePackage) {
        ILocalPromotionService iLocalPromotionServiceLIZIZ;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        List<? extends InterfaceC1082590eAY> list = C1091880ePX.g;
        if (!C1086240eGR.LIZIZ(C1092010ePk.LJFF, C1086240eGR.LIZJ(aweme, sharePackage))) {
            return false;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (aweme != null) {
            if (aweme.isLiveReplay()) {
                return false;
            }
            if (aweme.getAwemeType() == 108 && aweme.getVideoControl() != null) {
                VideoControl videoControl = aweme.getVideoControl();
                Intrinsics.checkNotNull(videoControl);
                if (!C0G0D.LIZLLL(videoControl.allowDouplus)) {
                    return false;
                }
            }
        }
        if (!AccountProxyService.userService().isLogin()) {
            if (!C01Z8.LIZIZ.LIZ.getWithDouplusEntry().booleanValue()) {
                return false;
            }
        } else {
            if (CommonAdDataBaseUtils.LJLJJI(aweme) && !ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            }
            return false;
        }
        if (!C1086240eGR.LIZLLL(aweme) && !PhotosService.LIZIZ.LJJJ().isSlides(aweme) && !C21629519e6.LJJIJIIJIL(aweme) && (iLocalPromotionServiceLIZIZ = LocalPromotionServiceImpl.LIZIZ()) != null) {
            return iLocalPromotionServiceLIZIZ.LIZ(aweme);
        }
        return false;
    }
}
