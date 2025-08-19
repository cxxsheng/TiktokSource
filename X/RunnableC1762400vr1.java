package X;

import com.ss.android.medialib.qr.PicScanner;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vr1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class RunnableC1762400vr1 implements Runnable {
    public CallbackRunnable _d_p;
    public PicScanner a;
    public final /* synthetic */ C1762140vqb b;

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC1763420vsf interfaceC1763420vsf;
        IQRCodeScanner.OnEnigmaScanListener onEnigmaScanListener;
        PicScanner picScanner = this.a;
        C1762140vqb c1762140vqb = this.b;
        synchronized (c1762140vqb) {
            if (picScanner != null) {
                if (Intrinsics.areEqual(picScanner, c1762140vqb.e) && picScanner.isValid()) {
                    if (!picScanner.isSuccess() && (interfaceC1763420vsf = c1762140vqb.d) != null && (onEnigmaScanListener = ((C21327718Rs) interfaceC1763420vsf).LIZ.LIZIZ) != null) {
                        onEnigmaScanListener.onFail(-2002);
                    }
                }
            }
        }
    }

    public RunnableC1762400vr1(C1762140vqb c1762140vqb) {
        this.b = c1762140vqb;
    }
}
