package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.countdown.CountDownDispatcher;
import com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0kJd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class RunnableC1318860kJd implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ CountDownDispatcher a;

    public RunnableC1318860kJd(CountDownDispatcher countDownDispatcher) {
        this.a = countDownDispatcher;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            return;
        }
        boolean zLJIILJJIL = LongerVideoProxyService.landscapeService().LJIILJJIL();
        CountDownDispatcher countDownDispatcher = this.a;
        C1318920kJj.LIZ(topActivity, countDownDispatcher.LIZ / 1000, countDownDispatcher.LJFF, zLJIILJJIL, countDownDispatcher.LJI);
    }
}
