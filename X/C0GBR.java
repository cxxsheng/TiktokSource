package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GBR, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GBR extends C852090XOa {
    public final User q;

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        Integer showMusicianCardInSidebar;
        User user = this.q;
        if (user == null || (showMusicianCardInSidebar = user.getShowMusicianCardInSidebar()) == null || showMusicianCardInSidebar.intValue() != 1) {
            return false;
        }
        return true;
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIL() {
        String uid;
        super.LJJIL();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "navigation_panel");
        User user = this.q;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("user_id", uid);
        User user2 = this.q;
        int i = 0;
        if (user2 != null && user2.getVerificationType() == 2) {
            i = 1;
        }
        eventMapBuilderNewBuilder.appendParam("is_yellow_musician", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("slider_profile_musician_center_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileMusicianCenterComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileMusicianCenterComponent", "onViewCreated", "()V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0GBR(C849860XFl sContext) {
        User curUser;
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService != null) {
            curUser = iAccountUserServiceUserService.getCurUser();
        } else {
            curUser = null;
        }
        this.q = curUser;
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        String uid;
        int i;
        super.LJJJLL(interfaceC828980WXd, c0xf7);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "navigation_panel");
        User user = this.q;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("user_id", uid);
        User user2 = this.q;
        if (user2 != null && user2.getVerificationType() == 2) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_yellow_musician", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("slider_profile_musician_center_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileMusicianCenterComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileMusicianCenterComponent", "onClick", "(Lcom/ss/android/ugc/aweme/sidebar/ui/ISideBarCellView;Lcom/ss/android/ugc/aweme/sidebar/tips/data/TipsCellData;)V", "0");
    }
}
