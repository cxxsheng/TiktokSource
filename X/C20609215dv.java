package X;

import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.15dv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20609215dv {
    public InterfaceC20609715e0 LIZ;
    public final C20609415dx LIZIZ = new IAccountUserService.IAccountUserChangeListener() { // from class: X.15dx
        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final String getListenerTag() {
            return "LiveHostUser";
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogout(User user) {
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogin(User user) {
            C20609215dv c20609215dv = this.a;
            c20609215dv.getClass();
            com.bytedance.android.live.base.model.user.User userLIZIZ = C2251271CxG.LIZIZ(user);
            InterfaceC20609715e0 interfaceC20609715e0 = c20609215dv.LIZ;
            if (interfaceC20609715e0 != null && userLIZIZ != null) {
                interfaceC20609715e0.LIZIZ("Login", true);
            }
            C20609215dv c20609215dv2 = this.a;
            c20609215dv2.getClass();
            com.bytedance.android.live.base.model.user.User userLIZIZ2 = C2251271CxG.LIZIZ(user);
            InterfaceC20609715e0 interfaceC20609715e02 = c20609215dv2.LIZ;
            if (interfaceC20609715e02 != null && userLIZIZ2 != null) {
                interfaceC20609715e02.LIZ();
            }
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserInfoUpdate(User user, User user2) {
            C20609215dv c20609215dv = this.a;
            c20609215dv.getClass();
            com.bytedance.android.live.base.model.user.User userLIZIZ = C2251271CxG.LIZIZ(user2);
            InterfaceC20609715e0 interfaceC20609715e0 = c20609215dv.LIZ;
            if (interfaceC20609715e0 != null && userLIZIZ != null) {
                interfaceC20609715e0.LIZIZ("Update", true);
            }
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserSwitched(User user, User user2) {
            C20609215dv c20609215dv = this.a;
            c20609215dv.getClass();
            com.bytedance.android.live.base.model.user.User userLIZIZ = C2251271CxG.LIZIZ(user2);
            InterfaceC20609715e0 interfaceC20609715e0 = c20609215dv.LIZ;
            if (interfaceC20609715e0 != null && userLIZIZ != null) {
                interfaceC20609715e0.LIZIZ("Switch", true);
            }
        }
    };
    public final C20609315dw LIZJ = new IAccountService.ILoginOrLogoutListener() { // from class: X.15dw
        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final String getListenerTag() {
            return "LiveHostUser";
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final void onAccountResult(int i, boolean z, int i2, User user) {
            InterfaceC20609715e0 interfaceC20609715e0;
            if (i == 3 && (interfaceC20609715e0 = this.a.LIZ) != null) {
                interfaceC20609715e0.LIZIZ("Logout", false);
            }
        }
    };
}
