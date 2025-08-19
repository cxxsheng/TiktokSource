package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wof, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C838820Wof extends C852090XOa {
    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZ() {
        super.LJJIIZ();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "navigation_panel");
        eventMapBuilderNewBuilder.appendParam("params_for_special", "tppp");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        eventMapBuilderNewBuilder.appendParam("aid", appContextManager.getAppId());
        eventMapBuilderNewBuilder.appendParam(Constants.EXTRA_KEY_APP_VERSION, appContextManager.getVersionCode());
        eventMapBuilderNewBuilder.appendParam("app_platform", "native");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_insurance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileGuaranteeComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileGuaranteeComponent", "onComponentShow", "()V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C838820Wof(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "navigation_panel");
        eventMapBuilderNewBuilder.appendParam("params_for_special", "tppp");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        eventMapBuilderNewBuilder.appendParam("aid", appContextManager.getAppId());
        eventMapBuilderNewBuilder.appendParam(Constants.EXTRA_KEY_APP_VERSION, appContextManager.getVersionCode());
        eventMapBuilderNewBuilder.appendParam("app_platform", "native");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_insurance_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileGuaranteeComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileGuaranteeComponent", "clickMyGuarantee", "()V", "0");
        super.LJJJLL(interfaceC828980WXd, c0xf7);
    }
}
