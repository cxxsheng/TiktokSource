package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0PAs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C644790PAs {
    public final int LIZ = ((Number) C0Q6W.d.getValue(null, C0Q6W.LIZ[235])).intValue();
    public InterfaceC644860PAz LIZIZ;
    public boolean LIZJ;
    public final TransmitHandler LIZLLL;
    public final RunnableC644840PAx LJ;

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0PAx] */
    public C644790PAs() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CustomVideoMixerDetector_<init>_handler");
        this.LIZLLL = transmitHandler;
        this.LJ = new Runnable() { // from class: X.0PAx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ALogger.i("CustomVideoMixerDetector", "detectFirstFrameTask run");
                if (this.a.LIZJ) {
                    ALogger.i("CustomVideoMixerDetector", "detectFirstFrameTask success");
                    InterfaceC644860PAz interfaceC644860PAz = this.a.LIZIZ;
                    if (interfaceC644860PAz != null) {
                        interfaceC644860PAz.LIZ();
                        return;
                    }
                    return;
                }
                ALogger.e("CustomVideoMixerDetector", "detectFirstFrameTask failed");
                InterfaceC644860PAz interfaceC644860PAz2 = this.a.LIZIZ;
                if (interfaceC644860PAz2 != null) {
                    interfaceC644860PAz2.LIZIZ();
                }
            }
        };
    }
}
