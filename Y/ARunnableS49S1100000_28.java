package Y;

import X.C0VSS;
import X.C1345970l1M;
import android.app.Activity;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.tools.external.parse.PublishVideoJumpActivity;

/* loaded from: classes22.dex */
public class ARunnableS49S1100000_28 implements Runnable {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS49S1100000_28 aRunnableS49S1100000_28) {
        C1345970l1M c1345970l1M = (C1345970l1M) aRunnableS49S1100000_28.l1;
        String str = aRunnableS49S1100000_28.s0;
        Activity activity = c1345970l1M.LJ;
        if (activity != null) {
            String string = activity.getString(R.string.__res_0x7f1181fe);
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("login_title", string);
            AccountProxyService.showLogin(currentActivity, str, "click_duet_button", c0vss.LIZ);
        }
    }

    public static final void run$1(ARunnableS49S1100000_28 aRunnableS49S1100000_28) {
        final PublishVideoJumpActivity publishVideoJumpActivity = (PublishVideoJumpActivity) aRunnableS49S1100000_28.l1;
        final String str = aRunnableS49S1100000_28.s0;
        publishVideoJumpActivity.getClass();
        CrashlyticsWrapper.log("PublishVideoJumpActivity", "handleUnLogin state");
        String string = publishVideoJumpActivity.getString(R.string.__res_0x7f116b69);
        C0VSS c0vss = new C0VSS();
        c0vss.LIZ.putString("login_title", string);
        AccountProxyService.showLogin(publishVideoJumpActivity, "publish_video", "schema", c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.0l6E
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                CrashlyticsWrapper.log("PublishVideoJumpActivity", "login result OK");
                publishVideoJumpActivity.Y3(str);
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultCancelled(Bundle bundle) {
                CrashlyticsWrapper.log("PublishVideoJumpActivity", "login result canceled");
                publishVideoJumpActivity.finish();
            }
        });
    }

    public ARunnableS49S1100000_28(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
