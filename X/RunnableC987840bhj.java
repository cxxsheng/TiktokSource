package X;

import androidx.fragment.app.DialogFragment;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyBottomDialogFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0bhj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC987840bhj implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ DialogFragment a;

    public RunnableC987840bhj(DialogFragment dialogFragment) {
        this.a = dialogFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DialogFragment dialogFragment = this.a;
        if (dialogFragment instanceof NearbyBottomDialogFragment) {
            ((NearbyBottomDialogFragment) dialogFragment).requireClose(true);
        } else {
            dialogFragment.dismissAllowingStateLoss();
        }
    }
}
