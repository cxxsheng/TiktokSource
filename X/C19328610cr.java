package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.10cr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19328610cr {
    public static final C19328410cp LIZ = new IAccountService.ILoginOrLogoutListener() { // from class: X.10cp
        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final String getListenerTag() {
            return "RecommendUserDialogManager";
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final void onAccountResult(int i, boolean z, int i2, User user) {
            if (i != 2 && i != 3) {
                return;
            }
            C19328810ct.LIZ = null;
            AccountProxyService.get().removeLoginOrLogoutListener(C19328610cr.LIZ);
        }
    };
}
