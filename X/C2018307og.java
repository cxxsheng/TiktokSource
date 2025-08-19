package X;

import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07og, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2018307og {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, final Function1 function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (AccountProxyService.userService().isLogin()) {
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
                return;
            }
            return;
        }
        AccountProxyService.showLogin(context, "", "", null, new AccountProxyService.OnLoginCallback() { // from class: X.07of
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.TRUE);
                }
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultCancelled(Bundle bundle) {
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.FALSE);
                }
            }
        });
    }
}
