package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XSn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C853260XSn extends C852090XOa {
    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZ() {
        super.LJJIIZ();
        LJJLI("local_ads_show");
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null) {
            if (curUser.localAdsUserTag || curUser.userHadLocalAds) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C853260XSn(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    public static void LJJLI(String str) {
        int i;
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null && curUser.localAdsUserTag) {
            i = 1;
        } else {
            i = 2;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("local_ads_exposure_position", 2);
        eventMapBuilderNewBuilder.appendParam("local_ads_entrance_level", 1);
        eventMapBuilderNewBuilder.appendParam("local_ads_entrance_type", 1);
        eventMapBuilderNewBuilder.appendParam("local_identity", i);
        eventMapBuilderNewBuilder.appendParam("entrance_type", "benditui-app-more-hot");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileLocalPromotionComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileLocalPromotionComponent", "showOrClickLocalPromotion", "(Ljava/lang/String;)V", "0");
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        LJJLI("local_ads_click");
        C2397761Imx.LIZIZ.getActivityRouterUtils().LIZIZ(this.a.LIZ.getActivity());
    }
}
