package X;

import com.bytedance.dux.toast.CircleLoadingDialog;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.setting.ui.DiskDeepCleanActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1Bqy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class RunnableC2221891Bqy implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ DiskDeepCleanActivity a;

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        DiskDeepCleanActivity diskDeepCleanActivity = this.a;
        CircleLoadingDialog circleLoadingDialog = diskDeepCleanActivity.f12287X;
        if (circleLoadingDialog != null && (i = circleLoadingDialog.LJFF) < 99) {
            circleLoadingDialog.LIZJ(i + 1);
            if (diskDeepCleanActivity.C1 == null) {
                diskDeepCleanActivity.C1 = new RunnableC2221891Bqy(diskDeepCleanActivity);
            }
            RunnableC2221891Bqy runnableC2221891Bqy = diskDeepCleanActivity.C1;
            if (runnableC2221891Bqy != null) {
                QmiHandler.removeCallbacks2(diskDeepCleanActivity.P1, runnableC2221891Bqy);
                diskDeepCleanActivity.P1.postDelayed(runnableC2221891Bqy, 100L);
            }
        }
    }

    public RunnableC2221891Bqy(DiskDeepCleanActivity diskDeepCleanActivity) {
        this.a = diskDeepCleanActivity;
    }
}
