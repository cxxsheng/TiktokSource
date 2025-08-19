package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.tools.external.changeban.ChangeBanMusicHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GiZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class RunnableC427360GiZ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ChangeBanMusicHelper a;

    public RunnableC427360GiZ(ChangeBanMusicHelper changeBanMusicHelper) {
        this.a = changeBanMusicHelper;
    }

    @Override // java.lang.Runnable
    public final void run() {
        QmiHandler.removeMessages2(this.a.LJIJ, 0);
        DoubleBallLoadingDialog doubleBallLoadingDialog = this.a.LIZJ;
        if (doubleBallLoadingDialog != null) {
            try {
                Intrinsics.checkNotNull(doubleBallLoadingDialog);
                doubleBallLoadingDialog.dismiss();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.changeban.ChangeBanMusicHelper$dismissDialog$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
            }
            this.a.LIZJ = null;
        }
    }
}
