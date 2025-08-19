package X;

import com.bytedance.dux.toast.CircleLoadingDialog;
import com.ss.android.ugc.aweme.setting.ui.DiskDeepCleanActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1Bqz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class RunnableC2221901Bqz implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ DiskDeepCleanActivity a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public RunnableC2221901Bqz(DiskDeepCleanActivity diskDeepCleanActivity, int i, int i2) {
        this.a = diskDeepCleanActivity;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CircleLoadingDialog circleLoadingDialog = this.a.f12287X;
        if (circleLoadingDialog != null) {
            circleLoadingDialog.LIZJ((int) ((this.b / this.c) * 100));
        }
    }
}
