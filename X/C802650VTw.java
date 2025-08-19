package X;

import android.app.Activity;
import android.os.Bundle;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.logout.AccountSwitcher;
import com.ss.android.ugc.aweme.account.business.switchaccount.PushSwitchAccountManager;
import org.json.JSONException;

/* renamed from: X.0VTw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C802650VTw implements C0VYM {
    public final /* synthetic */ Activity LIZ;
    public final /* synthetic */ C801500VPl LIZIZ;
    public final /* synthetic */ Bundle LIZJ;
    public final /* synthetic */ C0VQK LIZLLL;

    @Override // X.C0VYM
    public final void onInitComplete() throws JSONException {
        PushSwitchAccountManager.LIZJ("TTTokenManager after init", null, null);
        AccountSwitcher.LJIIIIZZ(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL);
        AccountProxyService.get().removeTokenInitListener(this);
    }

    public C802650VTw(Activity activity, C801500VPl c801500VPl, Bundle bundle, C0VQK c0vqk) {
        this.LIZ = activity;
        this.LIZIZ = c801500VPl;
        this.LIZJ = bundle;
        this.LIZLLL = c0vqk;
    }
}
