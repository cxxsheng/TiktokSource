package X;

import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper;
import com.bytedance.gamecp.cloudgame_impl.view.ExitGuideFullscreenDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0POa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC648250POa implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ CloudGameDialogHelper a;

    public RunnableC648250POa(CloudGameDialogHelper cloudGameDialogHelper) {
        this.a = cloudGameDialogHelper;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ExitGuideFullscreenDialog exitGuideFullscreenDialog = this.a.c;
        if (exitGuideFullscreenDialog != null) {
            exitGuideFullscreenDialog.dismissAllowingStateLoss();
        }
        this.a.c = null;
    }
}
