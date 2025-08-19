package X;

import android.hardware.Camera;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0wBE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class RunnableC1774930wBE implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ InterfaceC1775110wBW a;
    public final /* synthetic */ C1774960wBH b;

    @Override // java.lang.Runnable
    public final void run() {
        C1774870wB8 c1774870wB8 = this.b.LIZJ;
        InterfaceC1775110wBW interfaceC1775110wBW = this.a;
        Camera camera = c1774870wB8.LIZ;
        if (camera != null && c1774870wB8.LJ) {
            C1774940wBF c1774940wBF = c1774870wB8.LJIIL;
            c1774940wBF.a = interfaceC1775110wBW;
            camera.setOneShotPreviewCallback(c1774940wBF);
        }
    }

    public RunnableC1774930wBE(C1774960wBH c1774960wBH, C1775100wBV c1775100wBV) {
        this.b = c1774960wBH;
        this.a = c1775100wBV;
    }
}
