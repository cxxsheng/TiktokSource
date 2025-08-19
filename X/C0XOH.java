package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XOH, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XOH extends C852090XOa {
    @Override // X.C852090XOa
    public final Bundle LJJJJLI() {
        Bundle bundle = new Bundle();
        bundle.putString("enter_method", "personal_sidebar");
        bundle.putString("previous_page", "personal_homepage");
        return bundle;
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJLIJ() {
        super.LJJIJLIJ();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("function_name", "稍后再看");
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_watch_later_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileWatchLaterComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileWatchLaterComponent", "onSideBarOpen", "()V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XOH(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        super.LJJJLL(interfaceC828980WXd, c0xf7);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("function_name", "稍后再看");
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_watch_later_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileWatchLaterComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileWatchLaterComponent", "mobEvent", "()V", "0");
    }
}
