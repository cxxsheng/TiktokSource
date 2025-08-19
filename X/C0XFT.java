package X;

import android.content.Context;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XFT, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XFT extends C852090XOa {
    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        return false;
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJLIJ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "navigation_panel");
        C851220XKr c851220XKr = C851220XKr.LIZIZ;
        int iLJIILJJIL = c851220XKr.LJIILJJIL();
        if (iLJIILJJIL > 0) {
            if (c851220XKr.LJIILLIIL()) {
                eventMapBuilderNewBuilder.appendParam("dot_type", "badge_number");
                eventMapBuilderNewBuilder.appendParam("dot_cnt", iLJIILJJIL);
            } else {
                eventMapBuilderNewBuilder.appendParam("dot_type", "badge_dot_default");
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_module_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileNotificationComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileNotificationComponent", "onSideBarOpen", "()V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XFT(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        Context context = this.a.LIZ.getContext();
        if (context != null) {
            C851220XKr c851220XKr = C851220XKr.LIZIZ;
            c851220XKr.LJIIJJI(context, c851220XKr.LJFF(), "通知消息", null);
        }
        C851220XKr c851220XKr2 = C851220XKr.LIZIZ;
        c851220XKr2.LJIJJ();
        c851220XKr2.LJIIJ(3);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "navigation_panel");
        int iLJIILJJIL = c851220XKr2.LJIILJJIL();
        if (iLJIILJJIL > 0) {
            if (c851220XKr2.LJIILLIIL()) {
                eventMapBuilderNewBuilder.appendParam("dot_type", "badge_number");
                eventMapBuilderNewBuilder.appendParam("dot_cnt", iLJIILJJIL);
            } else {
                eventMapBuilderNewBuilder.appendParam("dot_type", "badge_dot_default");
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_module_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileNotificationComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileNotificationComponent", "clickNotification", "()V", "0");
    }
}
