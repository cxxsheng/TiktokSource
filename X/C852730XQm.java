package X;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XQm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C852730XQm extends C852090XOa {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C852730XQm(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, java.lang.String] */
    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "navigation_panel");
        eventMapBuilderNewBuilder.appendParam("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_access_cooperator_index", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfilePartnerListComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfilePartnerListComponent", "clickAccessPartnerList", "()V", "0");
        Intent intent = new Intent();
        intent.putExtra("show_load_dialog", true);
        intent.putExtra("hide_nav_bar", true);
        String thirdPartyList = ComplianceBusinessServiceImpl.LIZ().getThirdPartyList();
        if (thirdPartyList == null) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = C852720XQl.LIZIZ.LIZ();
            }
            thirdPartyList = (String) callScope.getCallResult().value;
        }
        if (TextUtils.isEmpty(thirdPartyList)) {
            Object obj = this.a.LJ.get("schema");
            if (!(obj instanceof String) || (thirdPartyList = (String) obj) == null) {
                thirdPartyList = "";
            }
        }
        intent.setData(Uri.parse(thirdPartyList));
        AppBaseUtils.LIZJ(this.a.LIZ.getContext(), intent);
    }
}
