package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XOd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C852120XOd extends C852090XOa {
    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        AccountProxyService.loginService().LJIILIIL();
        if (AccountProxyService.userService().isLogin()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C852120XOd(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        FragmentActivity activity = this.a.LIZ.getActivity();
        if (activity != null) {
            AccountProxyService.loginService().LJJIFFI(activity, this.p.LJ(), "switch_account");
        }
    }
}
