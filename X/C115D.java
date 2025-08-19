package X;

import android.text.TextUtils;
import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.115D, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C115D extends C852090XOa {
    public final User q;

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIL() {
        super.LJJIL();
        XBridge.INSTANCE.registerIDLMethod(C0KLQ.class, XBridgePlatformType.ALL, "DEFAULT");
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        String bindPhone;
        User user = this.q;
        if (user != null) {
            bindPhone = user.getBindPhone();
        } else {
            bindPhone = null;
        }
        return !TextUtils.isEmpty(bindPhone);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C115D(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.q = AccountProxyService.userService().getCurUser();
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "navigation_panel");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_ringtone_service", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileRingtoneCenterComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileRingtoneCenterComponent", "clickRingtoneCenter", "()V", "0");
        C2249061Cth.LIZLLL();
        C2249061Cth.LJFF.LJIIIZ(SharePrefCache.inst().getMusicRingtoneScheme().getCache());
    }
}
