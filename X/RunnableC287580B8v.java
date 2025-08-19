package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.ad_xplayer_impl.AdXPlayerContainerV2;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0B8v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class RunnableC287580B8v implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AdXPlayerContainerV2 a;
    public final /* synthetic */ Runnable b;

    public RunnableC287580B8v(AdXPlayerContainerV2 adXPlayerContainerV2, RunnableC1569800qqN runnableC1569800qqN) {
        this.a = adXPlayerContainerV2;
        this.b = runnableC1569800qqN;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity = this.a.h;
        if (activity != null) {
            activity.finish();
        }
        Runnable runnable = this.b;
        if (runnable != null) {
            runnable.run();
        }
    }
}
