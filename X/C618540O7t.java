package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O7t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C618540O7t implements AccountProxyService.OnLoginCallback {
    public final /* synthetic */ Function0 a;

    public C618540O7t(Function0 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.a = function;
    }

    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
    }

    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
    public final /* synthetic */ void onResultOK() {
        this.a.invoke();
    }
}
