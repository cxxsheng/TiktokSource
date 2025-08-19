package X;

import com.bytedance.android.gamecp.host_api.user.UserChangedCallback;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Im, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19774912Im {
    public UserChangedCallback LIZ;
    public final C19775112Io LIZIZ = new IAccountUserService.IAccountUserChangeListener() { // from class: X.12Io
        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final String getListenerTag() {
            return "HostUserServiceImpl";
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogout(User user) {
            Intrinsics.checkNotNullParameter(user, "user");
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogin(User user) {
            Intrinsics.checkNotNullParameter(user, "user");
            UserChangedCallback userChangedCallback = this.a.LIZ;
            if (userChangedCallback != null) {
                userChangedCallback.onUserChanged(true);
            }
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserInfoUpdate(User user, User newUser) {
            Intrinsics.checkNotNullParameter(newUser, "newUser");
            UserChangedCallback userChangedCallback = this.a.LIZ;
            if (userChangedCallback != null) {
                userChangedCallback.onUserChanged(true);
            }
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserSwitched(User oldUser, User newUser) {
            Intrinsics.checkNotNullParameter(oldUser, "oldUser");
            Intrinsics.checkNotNullParameter(newUser, "newUser");
            UserChangedCallback userChangedCallback = this.a.LIZ;
            if (userChangedCallback != null) {
                userChangedCallback.onUserChanged(true);
            }
        }
    };
    public final C19775012In LIZJ = new IAccountService.ILoginOrLogoutListener() { // from class: X.12In
        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final String getListenerTag() {
            return "HostUserServiceImpl";
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final void onAccountResult(int i, boolean z, int i2, User user) {
            UserChangedCallback userChangedCallback;
            if (i == 3 && (userChangedCallback = this.a.LIZ) != null) {
                userChangedCallback.onUserChanged(false);
            }
        }
    };
}
