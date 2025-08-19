package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gt7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C433900Gt7 extends C852090XOa {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C433900Gt7(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        String str;
        Object obj = this.a.LJ.get("schema");
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            str = "aweme://webview/?url=https%3A%2F%2Ffinedu.douyin.com%2Flearning&title=%20&loading_bgcolor=ffffff&status_bar_color=ff4300&container_bgcolor=ff4300&hide_nav_bar=1";
        }
        C2249061Cth.LIZLLL();
        C2249061Cth.LJFF.LJIIIZ(str);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "navigation_panel");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_investor_page", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileTreasureSchoolComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileTreasureSchoolComponent", "clickTreasureSchool", "()V", "0");
    }
}
