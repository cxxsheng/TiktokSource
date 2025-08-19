package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.1435, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1435 {
    public static final AnonymousClass1435 LIZ = new AnonymousClass1435();
    public static Keva LIZIZ;

    static {
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.1436
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "TopUserControl";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (z) {
                    if (i == 1 || i == 3 || i == 2) {
                        AnonymousClass1435.LIZ.getClass();
                        AnonymousClass1435.LIZIZ = C435001ft.LIZ("skylight_top_user");
                    }
                }
            }
        });
        LIZIZ = C435001ft.LIZ("skylight_top_user");
    }
}
