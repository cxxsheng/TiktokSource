package X;

import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.external.parse.ComposerDownloadHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0l5x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class RunnableC1348820l5x implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ComposerDownloadHelper a;

    public RunnableC1348820l5x(ComposerDownloadHelper composerDownloadHelper) {
        this.a = composerDownloadHelper;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ComposerDownloadHelper composerDownloadHelper = this.a;
        TimonTransmit.android_app_Activity_runOnUiThread(composerDownloadHelper.LIZJ(), new RunnableC1348810l5w(composerDownloadHelper));
        DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f112620).show();
        this.a.LIZJ().finish();
    }
}
