package X;

import com.bytedance.gamecp.cloudgame_impl.dialog.CloudGameAnnouncementDialog;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.123U, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C123U implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ CloudGameDialogHelper a;

    public C123U(CloudGameDialogHelper cloudGameDialogHelper) {
        this.a = cloudGameDialogHelper;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CloudGameAnnouncementDialog cloudGameAnnouncementDialog = this.a.f;
        if (cloudGameAnnouncementDialog != null) {
            cloudGameAnnouncementDialog.dismissAllowingStateLoss();
        }
        this.a.f = null;
    }
}
