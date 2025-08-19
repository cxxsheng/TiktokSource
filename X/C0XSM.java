package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XSM, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XSM extends C852090XOa {
    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        return C2397761Imx.LIZIZ.shouldShowDouShopEntry(AccountProxyService.userService().getCurUser());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XSM(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        C2397761Imx.LIZIZ.getActivityRouterUtils().LIZ(this.a.LIZ.getActivity());
    }
}
