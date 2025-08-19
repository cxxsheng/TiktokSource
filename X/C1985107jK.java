package X;

import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07jK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1985107jK {
    public static final void LIZ(Context context, String enterFrom, final Function0 action) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(action, "action");
        if (AccountProxyService.userService().isLogin()) {
            action.invoke();
        } else {
            AccountProxyService.showLogin(context, enterFrom, "click_time_manage", null, new AccountProxyService.OnLoginCallback() { // from class: X.07jJ
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    action.invoke();
                }
            });
        }
    }
}
