package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.account.AccountProxyService;

/* renamed from: X.05ON, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05ON implements AccountProxyService.OnLoginCallback {
    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
    }

    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
    public final void onResultOK() {
        throw null;
    }
}
