package X;

import android.app.Activity;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.03kS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class RunnableC972903kS implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ShareFissionFeedVM a;
    public final /* synthetic */ String b;

    public RunnableC972903kS(ShareFissionFeedVM shareFissionFeedVM, String str) {
        this.a = shareFissionFeedVM;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ShareFissionFeedVM shareFissionFeedVM = this.a;
        final String str = this.b;
        shareFissionFeedVM.getClass();
        final Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = ActivityStack.getTopActivity();
        }
        if (str != null && str.length() != 0 && currentActivity != null && !currentActivity.isDestroyed() && !currentActivity.isFinishing()) {
            C537801wT.LIZIZ(new Runnable() { // from class: X.03hY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, currentActivity, str, null, null, 0, true, null, false, 204, null);
                }
            });
        }
    }
}
