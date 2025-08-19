package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.15FN, reason: invalid class name */
/* loaded from: classes38.dex */
public class C15FN implements Runnable {
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        if (!ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            AccountProxyService.userService().isLogin();
        }
    }
}
