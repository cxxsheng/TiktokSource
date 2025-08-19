package X;

import com.bytedance.dux.toast.CircleLoadingDialog;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1Br0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class RunnableC2221911Br0 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ DiskManagerActivity a;

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        DiskManagerActivity diskManagerActivity = this.a;
        CircleLoadingDialog circleLoadingDialog = diskManagerActivity.W;
        if (circleLoadingDialog != null && (i = circleLoadingDialog.LJFF) < 99) {
            circleLoadingDialog.LIZJ(i + 1);
            if (diskManagerActivity.C1 == null) {
                diskManagerActivity.C1 = new RunnableC2221911Br0(diskManagerActivity);
            }
            RunnableC2221911Br0 runnableC2221911Br0 = diskManagerActivity.C1;
            if (runnableC2221911Br0 != null) {
                QmiHandler.removeCallbacks2(diskManagerActivity.g2, runnableC2221911Br0);
                diskManagerActivity.g2.postDelayed(runnableC2221911Br0, 100L);
            }
        }
    }

    public RunnableC2221911Br0(DiskManagerActivity diskManagerActivity) {
        this.a = diskManagerActivity;
    }
}
