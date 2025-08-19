package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.commercialize.utils.TrueViewPlayRecorder;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18iE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class RunnableC21400318iE implements Runnable {
    public CallbackRunnable _d_p;
    public final TransmitHandler a;
    public final WeakReference<C215181192y> b;

    @Override // java.lang.Runnable
    public final void run() {
        C215181192y c215181192y = this.b.get();
        if (c215181192y == null) {
            return;
        }
        C21400218iD.LJIIIZ();
        TrueViewPlayRecorder.LIZ.LIZ(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition(), c215181192y.LJ);
        QmiHandler.removeCallbacks2(this.a, this);
        this.a.postDelayed(this, 200L);
    }

    public RunnableC21400318iE(C215181192y delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CommerceVideoDelegate$UpdateProgressTask_<init>_handler");
        this.a = transmitHandler;
        this.b = new WeakReference<>(delegate);
    }
}
