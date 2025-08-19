package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Gvi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435510Gvi implements InterfaceC435500Gvh {
    public final TransmitHandler LIZ;
    public final C435530Gvk LIZIZ;

    public C435510Gvi() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "UIMessageHandler_<init>_mUIHandler");
        this.LIZ = transmitHandler;
        this.LIZIZ = new C435530Gvk();
    }

    @Override // X.InterfaceC435500Gvh
    public final void LIZ(final C435590Gvq c435590Gvq, final Object obj) {
        this.LIZ.post(new Runnable() { // from class: X.0Gvj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.c.LIZIZ.LIZ(c435590Gvq, obj);
            }
        });
    }
}
