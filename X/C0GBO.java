package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GBO, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GBO extends C852090XOa {
    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZ() {
        super.LJJIIZ();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("user_id", AccountProxyService.userService().getCurUser().getUid());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("people_jury_enter_stable", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileCommunityBuildingComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileCommunityBuildingComponent", "onComponentShow", "()V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0GBO(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("user_id", AccountProxyService.userService().getCurUser().getUid());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("people_jury_click_stable", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileCommunityBuildingComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileCommunityBuildingComponent", "onClick", "(Lcom/ss/android/ugc/aweme/sidebar/ui/ISideBarCellView;Lcom/ss/android/ugc/aweme/sidebar/tips/data/TipsCellData;)V", "0");
        super.LJJJLL(interfaceC828980WXd, c0xf7);
    }
}
