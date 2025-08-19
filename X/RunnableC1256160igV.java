package X;

import com.ss.android.ugc.aweme.fps.AppLaunchFpsReportHelp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0igV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1256160igV implements Runnable {
    public static final RunnableC1256160igV a = new RunnableC1256160igV();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        if (AppLaunchFpsReportHelp.LJII) {
            i = 1;
        } else {
            i = 4;
        }
        AppLaunchFpsReportHelp.LIZLLL(i);
    }
}
