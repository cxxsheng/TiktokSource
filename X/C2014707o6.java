package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07o6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2014707o6 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(FragmentActivity context, boolean z, final Function0 doAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(doAction, "doAction");
        if (z && !AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(context, "ai_chat", "input", null, new AccountProxyService.OnLoginCallback() { // from class: X.07o5
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                }
            });
        } else {
            doAction.invoke();
        }
    }
}
