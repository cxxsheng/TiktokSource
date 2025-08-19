package X;

import android.content.Context;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.EnterpriseUserInfo;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.114z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194850114z extends C852090XOa {
    public C194847114w q;
    public final User r;

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJIIJIL() {
        super.LJJIJIIJIL();
        C194847114w c194847114w = this.q;
        if (c194847114w != null && c194847114w.LIZJ) {
            EnterpriseServiceImpl.LJJJJLL().LJIIIZ(c194847114w.LIZ);
        }
        this.q = null;
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJL() {
        super.LJJIJL();
        C194847114w c194847114w = this.q;
        if (c194847114w != null && c194847114w.LIZJ) {
            EnterpriseServiceImpl.LJJJJLL().LJIIIZ(c194847114w.LIZ);
        }
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIL() {
        super.LJJIL();
        this.q = EnterpriseServiceImpl.LJJJJLL().LJIIJJI(this.r, false);
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJLIJ() {
        String str;
        EnterpriseUserInfo enterpriseUserInfo;
        super.LJJIJLIJ();
        C194847114w c194847114w = this.q;
        String eRoleKey = null;
        if (c194847114w != null && c194847114w.LIZJ) {
            EnterpriseServiceImpl.LJJJJLL().LJJIIJZLJL(this.a.LIZ.getContext(), c194847114w.LIZ, c194847114w.LIZIZ);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null && (enterpriseUserInfo = curUser.getEnterpriseUserInfo()) != null) {
            eRoleKey = enterpriseUserInfo.getERoleKey();
        }
        eventMapBuilderNewBuilder.appendParam("role_id", eRoleKey);
        Object obj = this.a.LJ.get(MiPushMessage.KEY_TITLE);
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("button_name", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", "navigation_panel");
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", "personal_homepage");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("slider_profile_enterprise_service_center_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileEnterpriseComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileEnterpriseComponent", "onSideBarOpen", "()V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C194850114z(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.r = AccountProxyService.userService().getCurUser();
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        String str;
        String eRoleKey;
        String string;
        EnterpriseUserInfo enterpriseUserInfo;
        C1919040zvf c1919040zvfLJJIZ = EnterpriseServiceImpl.LJJJJLL().LJJIZ(this.r);
        Object obj = this.a.LJ.get("schema");
        C1554630qRu c1554630qRu = null;
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null && (enterpriseUserInfo = curUser.getEnterpriseUserInfo()) != null) {
            eRoleKey = enterpriseUserInfo.getERoleKey();
        } else {
            eRoleKey = null;
        }
        eventMapBuilderNewBuilder.appendParam("role_id", eRoleKey);
        eventMapBuilderNewBuilder.appendParam("enter_from", "navigation_panel");
        if (c1919040zvfLJJIZ == null || (string = c1919040zvfLJJIZ.LIZ) == null) {
            string = this.a.LIZ.getString(R.string.__res_0x7f11225a);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        eventMapBuilderNewBuilder.appendParam("button_name", string);
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", "personal_homepage");
        eventMapBuilderNewBuilder.appendParam("real_schema", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("slider_profile_enterprise_service_center_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileEnterpriseComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileEnterpriseComponent", "clickEnterpriseServiceCenter", "(Lcom/ss/android/ugc/aweme/enterprise/model/EliteCenterEntrance;)V", "0");
        C194847114w c194847114w = this.q;
        if (c194847114w != null && c194847114w.LIZJ) {
            IEnterpriseService iEnterpriseServiceLJJJJLL = EnterpriseServiceImpl.LJJJJLL();
            Context context = this.a.LIZ.getContext();
            C194847114w c194847114w2 = this.q;
            if (c194847114w2 != null) {
                c1554630qRu = c194847114w2.LIZIZ;
            }
            iEnterpriseServiceLJJJJLL.LJJIJIIJI(context, str, c1554630qRu);
        } else {
            C16ZC c16zc = new C16ZC(str);
            c16zc.LJ = true;
            c16zc.LIZJ = "slider";
            c16zc.LIZLLL = true;
            c16zc.LIZ();
        }
        Keva.getRepo("creatorCenter").storeBoolean("creatorCenterYellowDotShown", true);
        C19270310Kk.LIZIZ.LJIIIZ();
    }
}
