package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.luckybird.pendant.feature.playlet.PlayletPendantManager;

/* renamed from: X.0VLs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C800530VLs extends C782860Ugb {
    public static final C800530VLs LIZJ = new C800530VLs();

    static {
        AccountService.LIZLLL().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.0fWb
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "NewLuckyUserStateServiceImpl";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (z) {
                    if ((i == 3 || i == 2) && !AccountProxyService.userService().isLogin()) {
                        C1137170faa.LIZ(4, "NewLuckyUserStateServiceImpl", "onAccountResult: logout");
                        C1134360fW3.LIZIZ.put("PLAYLET", null);
                        boolean z2 = PlayletPendantManager.LIZ;
                        C1137170faa.LIZ(4, "PlayletPendantManager", "clearPlayletInfo");
                        boolean z3 = PlayletPendantManager.LIZ;
                        boolean z4 = PlayletPendantManager.LIZ;
                        boolean z5 = PlayletPendantManager.LIZ;
                    }
                }
            }
        });
    }
}
