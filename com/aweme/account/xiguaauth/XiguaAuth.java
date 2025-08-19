package com.aweme.account.xiguaauth;

import X.C0IGY;
import X.C0VA4;
import X.C0VXD;
import X.C810940Vkn;
import X.C810980Vkr;
import android.app.Activity;
import android.content.Intent;
import com.aweme.account.xiguaauth.XiguaAuth;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.iac.iacGen.api.IaC;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class XiguaAuth implements C0VA4 {
    public Activity LIZ;
    public C0IGY LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL = true;

    @Override // X.C0VA4
    public final String LIZ() {
        return "video_article";
    }

    @Override // X.C0VA4
    public final String LIZJ() {
        return "";
    }

    @Override // X.C0VA4
    public final String LJ() {
        return "video_article";
    }

    @Override // X.C0VA4
    public final String getPlatform() {
        return "video_article";
    }

    @Override // X.C0VA4
    public final void onActivityResult(int i, int i2, Intent intent) {
    }

    @Override // X.C0VA4
    public final void onDestroy() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    @Override // X.C0VA4
    public final String LJFF() {
        C0VXD.LIZ(IaC.INSTANCE).LIZ().LIZ.getClass();
        return "1639";
    }

    @Override // X.C0VA4
    public final void onResume() {
        boolean z = this.LIZLLL;
        if (z) {
            this.LIZLLL = false;
        } else {
            if (!z) {
                Worker.postMain(new Runnable() { // from class: X.0Vkm
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0IGY c0igy;
                        XiguaAuth xiguaAuth = this.a;
                        if (xiguaAuth.LIZJ && (c0igy = xiguaAuth.LIZIZ) != null) {
                            c0igy.onCancel();
                        }
                    }
                }, 1000);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    @Override // X.C0VA4
    public final void auth() {
        AccountLog.LIZJ("XiguaAuth", "start auth");
        if (this.LIZ == null) {
            C0IGY c0igy = this.LIZIZ;
            if (c0igy != null) {
                c0igy.onError(-100000, "activity is null!");
                return;
            }
            return;
        }
        AppJumpEntry.checkStartActivityAuth(TokenCert.Companion.with("bpea-account_login_xigua_authorize"), null, new ALambdaS903S0100000_19(this, 1));
        this.LIZJ = true;
    }

    @Override // X.C0VA4
    public final void LIZLLL(Activity activity, C0IGY result, String platform) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.LIZ = activity;
        this.LIZIZ = result;
        this.LIZJ = false;
        this.LIZLLL = true;
        C810980Vkr.LIZ = new C810940Vkn("xgkywi40w492rajc");
    }
}
