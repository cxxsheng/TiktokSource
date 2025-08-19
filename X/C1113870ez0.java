package X;

import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0ez0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1113870ez0 implements IAccountService.ILoginOrLogoutListener {
    public final /* synthetic */ AppWidgetKey a;
    public final /* synthetic */ boolean b;

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final String getListenerTag() {
        return "RefreshWidgetUtils";
    }

    public C1113870ez0(AppWidgetKey appWidgetKey, boolean z) {
        this.a = appWidgetKey;
        this.b = z;
        if (AccountProxyService.userService().isLogin()) {
            AccountProxyService.userService().getCurUser();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final void onAccountResult(int i, boolean z, int i2, User user) {
        if (i != 2) {
            if (i == 3) {
                ALog.i("RefreshWidgetUtils", "onAccountLogout");
                C1113850eyy.LIZ(this.a, this.b);
                ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                if (iLiveOuterServiceLLLLLLIL != null) {
                    iLiveOuterServiceLLLLLLIL.LLLILZ();
                    return;
                }
                return;
            }
            return;
        }
        ALog.i("RefreshWidgetUtils", "onAccountSwitch");
        C1113850eyy.LIZ(this.a, this.b);
        ILiveOuterService iLiveOuterServiceLLLLLLIL2 = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL2 == null) {
            return;
        }
        iLiveOuterServiceLLLLLLIL2.LLLILZ();
    }
}
