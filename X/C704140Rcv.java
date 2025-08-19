package X;

import Y.AObjectS496S0100000_16;
import android.view.Surface;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0Rcv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C704140Rcv implements InterfaceC2276321DwZ {
    public final /* synthetic */ C703870RcU LIZ;

    @Override // X.InterfaceC2276321DwZ
    public final void LIZIZ() {
        AObjectS496S0100000_16 aObjectS496S0100000_16 = new AObjectS496S0100000_16(this, 11);
        TransmitHandler transmitHandler = ThreadExtensionKt.LIZ;
        ThreadExtensionKt.LIZLLL(0L, aObjectS496S0100000_16);
    }

    public C704140Rcv(C703870RcU c703870RcU) {
        this.LIZ = c703870RcU;
    }

    @Override // X.InterfaceC2276321DwZ
    public final void LIZJ(Surface surface) {
        this.LIZ.Q0(surface);
    }

    @Override // X.InterfaceC2276321DwZ
    public final void LIZ(Surface surface, int i, int i2) {
        this.LIZ.P0(surface, i, i2);
    }
}
