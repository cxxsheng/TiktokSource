package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GBQ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GBQ extends C852090XOa {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0GBQ(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        super.LJJJLL(interfaceC828980WXd, c0xf7);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "navigation_panel");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_welfare_page", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfilePublicBenefitComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfilePublicBenefitComponent", "onClick", "(Lcom/ss/android/ugc/aweme/sidebar/ui/ISideBarCellView;Lcom/ss/android/ugc/aweme/sidebar/tips/data/TipsCellData;)V", "0");
    }
}
