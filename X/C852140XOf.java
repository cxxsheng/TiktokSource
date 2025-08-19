package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XOf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C852140XOf extends C852090XOa {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C852140XOf(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        String personalMessageList = ComplianceBusinessServiceImpl.LIZ().getPersonalMessageList();
        if (personalMessageList == null) {
            personalMessageList = "https://api.amemv.com/ucenter_web/app/aweme/personal_information_v2?append_common_params=1&hide_nav_bar=1";
        }
        if (interfaceC828980WXd != null) {
            interfaceC828980WXd.LJJLIIIJJIZ(null, personalMessageList);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "navigation_panel");
        eventMapBuilderNewBuilder.appendParam("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_personal_information_management", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfilePersonalInfoCollectionComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfilePersonalInfoCollectionComponent", "onClick", "(Lcom/ss/android/ugc/aweme/sidebar/ui/ISideBarCellView;Lcom/ss/android/ugc/aweme/sidebar/tips/data/TipsCellData;)V", "0");
    }
}
