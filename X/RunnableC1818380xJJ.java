package X;

import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0xJJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class RunnableC1818380xJJ implements Runnable {
    public static final RunnableC1818380xJJ a = new RunnableC1818380xJJ();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        XRLiveCoreController.a.getClass();
        IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
        if (iXRLiveCore != null) {
            iXRLiveCore.leaveRoom();
        }
    }
}
