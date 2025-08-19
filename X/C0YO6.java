package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YO6, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YO6 {
    public final ICommercializeFlowFeedCallback LIZ;
    public final TransmitHandler LIZIZ;

    public C0YO6(ICommercializeFlowFeedCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PlayTaskHelper_<init>_handler");
        this.LIZIZ = transmitHandler;
    }

    public final void LIZ(long j, Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        long currentPosition = j - this.LIZ.getCurrentPosition();
        if (currentPosition < 0) {
            currentPosition = 0;
        } else if (currentPosition < 0) {
            return;
        }
        this.LIZIZ.postDelayed(runnable, currentPosition);
    }
}
