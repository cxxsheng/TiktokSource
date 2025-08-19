package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;

/* renamed from: X.0V6h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C796520V6h implements IAccountService.OnLoginAndLogoutResult {
    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
    public final void onResult(int i, int i2, Object obj) {
        if (obj instanceof C796510V6g) {
            C796510V6g c796510V6g = (C796510V6g) obj;
            if (!c796510V6g.LIZJ) {
                AccountProxyService.userService().getCurUser().setBindPhone(c796510V6g.LIZ);
                AccountProxyService.userService().getCurUser().setPhoneBinded(true);
            }
            EventBusWrapper.post(new C803820VYj(c796510V6g.LIZ, c796510V6g.LIZIZ, c796510V6g.LIZJ));
        }
    }
}
