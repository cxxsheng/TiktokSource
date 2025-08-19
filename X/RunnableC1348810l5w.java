package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.tools.external.parse.ComposerDownloadHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0l5w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class RunnableC1348810l5w implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ComposerDownloadHelper a;

    public RunnableC1348810l5w(ComposerDownloadHelper composerDownloadHelper) {
        this.a = composerDownloadHelper;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            DoubleBallLoadingDialog doubleBallLoadingDialog = this.a.LIZ;
            if (doubleBallLoadingDialog != null) {
                doubleBallLoadingDialog.dismiss();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.par3.ComposerDownloadHelper$dismissDialog$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
        }
        this.a.LIZ = null;
    }
}
