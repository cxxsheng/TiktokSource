package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeFlowMemberServiceImpl;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1163, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1163 extends C852090XOa {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass1163(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        MobClick mobClickObtain = MobClick.obtain();
        mobClickObtain.setEventName("enter_phone_card_apply");
        mobClickObtain.setLabelName("more_setting");
        MobClickHelper.onEvent(mobClickObtain);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "settings_page");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_data_free_plan", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileFreeCardComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileFreeCardComponent", "clickFreeCard", "()V", "0");
        String strLJIIJ = FreeFlowMemberServiceImpl.LJIJI().LJIIJ();
        if (strLJIIJ != null && strLJIIJ.length() != 0) {
            FreeFlowMemberServiceImpl.LJIJI().LJII();
            C2249061Cth.LIZLLL();
            C2249061Cth c2249061Cth = C2249061Cth.LJFF;
            C029F c029fLIZ = C029G.LIZ(strLJIIJ);
            String string = this.a.LIZ.getString(R.string.__res_0x7f113313);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c029fLIZ.LIZ(MiPushMessage.KEY_TITLE, string);
            c2249061Cth.LJIIIZ(c029fLIZ.LIZIZ().toString());
        }
    }
}
