package X;

import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;

/* renamed from: X.1Hms, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2372231Hms extends TransmitTimerTask {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C2372211Hmq b;

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        try {
            StackCarrier.replay(this);
            LIZ();
        } finally {
            StackCarrier.restore(this);
        }
    }

    public final void LIZ() {
        int networkType;
        InterfaceC20052713Ri interfaceC20052713Ri = this.b.LJ;
        int networkRttMs = -1;
        if (interfaceC20052713Ri != null) {
            networkType = ((C20051913Ra) interfaceC20052713Ri).LIZ.LJIJJ.getNetworkType();
        } else {
            networkType = -1;
        }
        InterfaceC20052713Ri interfaceC20052713Ri2 = this.b.LJ;
        if (interfaceC20052713Ri2 != null) {
            networkRttMs = ((C20051913Ra) interfaceC20052713Ri2).LIZ.LJIJJ.getNetworkRttMs();
        }
        C445690HSy c445690HSyLJFF = C445690HSy.LJFF();
        String str = "unknown";
        if (c445690HSyLJFF.LIZ != 1000) {
            int i = c445690HSyLJFF.LIZIZ;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            str = "excellent";
                        }
                    } else {
                        str = "good";
                    }
                } else {
                    str = "medium";
                }
            } else {
                str = "weak";
            }
        }
        synchronized (this) {
            if (this.b.LIZ.size() >= this.b.LJII) {
                this.b.LIZ.remove(0);
                this.b.LIZIZ.remove(0);
                this.b.LIZJ.remove(0);
            }
            this.b.LIZ.add(Integer.valueOf(networkType));
            this.b.LIZIZ.add(Integer.valueOf(networkRttMs));
            this.b.LIZJ.add(str);
        }
    }

    public C2372231Hms(C2372211Hmq c2372211Hmq) {
        this.b = c2372211Hmq;
    }
}
