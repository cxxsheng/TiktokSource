package Y;

import X.C1420410mxQ;
import X.InterfaceC1420420mxR;
import io.reactivex.functions.Consumer;

/* loaded from: classes25.dex */
public class AConsumerS33S0110000_30 implements Consumer {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS33S0110000_30 aConsumerS33S0110000_30, Object obj) {
        C1420410mxQ c1420410mxQ = (C1420410mxQ) aConsumerS33S0110000_30.l0;
        boolean z = aConsumerS33S0110000_30.z1;
        InterfaceC1420420mxR interfaceC1420420mxR = c1420410mxQ.LIZ;
        if (interfaceC1420420mxR != null) {
            interfaceC1420420mxR.i(z);
        }
    }

    public static final void accept$2(AConsumerS33S0110000_30 aConsumerS33S0110000_30, Object obj) {
        C1420410mxQ c1420410mxQ = (C1420410mxQ) aConsumerS33S0110000_30.l0;
        boolean z = aConsumerS33S0110000_30.z1;
        InterfaceC1420420mxR interfaceC1420420mxR = c1420410mxQ.LIZ;
        if (interfaceC1420420mxR != null) {
            interfaceC1420420mxR.i(z);
        }
    }

    public static final void accept$1(AConsumerS33S0110000_30 aConsumerS33S0110000_30, Object obj) {
        C1420410mxQ c1420410mxQ = (C1420410mxQ) aConsumerS33S0110000_30.l0;
        boolean z = aConsumerS33S0110000_30.z1;
        Throwable th = (Throwable) obj;
        InterfaceC1420420mxR interfaceC1420420mxR = c1420410mxQ.LIZ;
        if (interfaceC1420420mxR != null) {
            interfaceC1420420mxR.LLLFF(z, (Exception) th);
        }
    }

    public static final void accept$3(AConsumerS33S0110000_30 aConsumerS33S0110000_30, Object obj) {
        C1420410mxQ c1420410mxQ = (C1420410mxQ) aConsumerS33S0110000_30.l0;
        boolean z = aConsumerS33S0110000_30.z1;
        Throwable th = (Throwable) obj;
        InterfaceC1420420mxR interfaceC1420420mxR = c1420410mxQ.LIZ;
        if (interfaceC1420420mxR != null) {
            interfaceC1420420mxR.LLLFF(z, (Exception) th);
        }
    }

    public AConsumerS33S0110000_30(C1420410mxQ c1420410mxQ, boolean z, int i) {
        this.$t = i;
        this.l0 = c1420410mxQ;
        this.z1 = z;
    }
}
