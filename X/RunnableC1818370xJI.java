package X;

import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0xJI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class RunnableC1818370xJI implements Runnable {
    public static final RunnableC1818370xJI a = new RunnableC1818370xJI();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        XRLiveCoreController.a.getClass();
        IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
        if (iXRLiveCore != null) {
            iXRLiveCore.reJoinRoom();
        }
    }
}
