package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GBU, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GBU extends C852090XOa {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0GBU(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "navigation_panel");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_trends", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileDynamicAlbumComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileDynamicAlbumComponent", "clickDynamicTab", "()V", "0");
        FragmentActivity activity = this.a.LIZ.getActivity();
        if (activity != null) {
            C19270310Kk.LIZIZ.LJIILIIL().LIZ(activity);
        }
        C19270310Kk.LIZIZ.LJIILIIL().LIZIZ();
    }
}
